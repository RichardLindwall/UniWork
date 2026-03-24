import re
import requests

class Client:
    def __init__(self, base_url="http://127.0.0.1:5000"):
        self.base_url = base_url
        
    def register(self, slot, number, email):
        url = f"{self.base_url}/register"
        data = {"slot": slot, "number": number, "email": email}
        
        response = requests.post(url, json=data)
        return response.json()
    
    def get_history(self, start_date, end_date):
        url = f"{self.base_url}/history"
        params = {"start_date": start_date, "end_date": end_date}
        response = requests.get(url, params=params)
        return response.json()

def validate_user_input(user_input):
    register_pattern = r"^register (\d{4}-\d{2}-\d{2} \d{2}:\d{2}) (\d+) ([^@\s]+@[^@\s]+\.[^@\s]+)$"
    history_pattern = r"^history (\d{4}-\d{2}-\d{2} \d{2}:\d{2}) (\d{4}-\d{2}-\d{2} \d{2}:\d{2})$"
    exit_pattern = r"^exit$"

    register_match = re.match(register_pattern, user_input)
    history_match = re.match(history_pattern, user_input)
    exit_match = re.match(exit_pattern, user_input)

    if register_match:
        return "register", register_match.groups()
    elif history_match:
        return "history", history_match.groups()
    elif exit_match:
        return "exit", ()
    else:
        return None, None
       
if __name__ == "__main__":
    client = Client()
    while True:
        user_input = input("Enter one of the following:\nregister YYYY-MM-DD HH:MM number email\nhistory YYYY-MM-DD HH:MM YYYY-MM-DD HH:MM\nexit\n").strip()
        command, args = validate_user_input(user_input)
        if command == "register":
            print(client.register(*args))
        elif command == "history":
            print(client.get_history(*args))
        elif command == "exit":
            break
        else:
            print("Invalid input. Please try again.")
        
        