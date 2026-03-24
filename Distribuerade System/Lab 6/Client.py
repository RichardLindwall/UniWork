from google.oauth2.credentials import Credentials
from googleapiclient.discovery import build
from googleapiclient.http import MediaFileUpload
from googleapiclient.errors import HttpError
import os

SCOPES = ['https://www.googleapis.com/auth/drive']
backup_folder_id = ''
local_directory = 'C:\\Users\\Richa\\OneDrive\\Desktop\\Distribuerade System\\Lab 6\\test'

def authenticate():
    creds = None
    # The file token.json stores the user's access and refresh tokens, and is
    # created automatically when the authorization flow completes for the first
    # time.
    if os.path.exists('token.json'):
        creds = Credentials.from_authorized_user_file('token.json', SCOPES)
    # If there are no (valid) credentials available, let the user log in.
    if not creds or not creds.valid:
        from google_auth_oauthlib.flow import InstalledAppFlow
        flow = InstalledAppFlow.from_client_secrets_file('credentials.json', SCOPES)
        creds = flow.run_local_server(port=0)
        # Save the credentials for the next run
        with open('token.json', 'w') as token:
            token.write(creds.to_json())
    return build('drive', 'v3', credentials=creds)

def get_files(service, folder_id):
    try:
        results = service.files().list(
            q=f"'{folder_id}' in parents",
            fields="files(id, name, size)"
        ).execute()
        return {file['name']: {'id': file['id'], 'size': file.get('size')} for file in results.get('files', [])}
    except HttpError as error:
        print(f"An error occurred: {error}")
        return {}

def upload_file(service, file_path, folder_id, existing_file=None):
    file_name = os.path.basename(file_path)
    if existing_file:
        media = MediaFileUpload(file_path, resumable=True)
        updated_file = service.files().update(
            fileId=existing_file['id'],
            media_body=media
        ).execute()
    else:
        media = MediaFileUpload(file_path, resumable=True)
        new_file = service.files().create(
            media_body=media,
            body={'name': file_name, 'parents': [folder_id]}
        ).execute()

def main():
    service = authenticate()
    
    backup_files = get_files(service, backup_folder_id)
    print(f"Backup files: {list(backup_files.keys())}")

    new_files = []
    for file_name in os.listdir(local_directory):
        file_path = os.path.join(local_directory, file_name)
        if os.path.isfile(file_path):
            existing_file = backup_files.get(file_name)
            if existing_file:
                if str(os.path.getsize(file_path)) != existing_file.get('size'):
                    new_files.append(file_name)
                    upload_file(service, file_path, backup_folder_id, existing_file)
            else:
                new_files.append(file_name)
                upload_file(service, file_path, backup_folder_id)

    print(f"New files uploaded or updated: {new_files}")

if __name__ == '__main__':
    main()
