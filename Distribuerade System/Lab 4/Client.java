import java.io.*;
import java.net.*;
import java.util.*;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

public class Client {
    private static final File fileDirectory = new File("C:\\Users\\Richa\\OneDrive\\Desktop\\Distribuerade System\\Lab 4\\Files");
    private static final String id = "1";
    private Socket s;
    private ObjectInputStream in;
    private ObjectOutputStream out;

    public static Set<FileInfo> getFiles(File path) {
        Set<FileInfo> set = new HashSet<FileInfo>();
        if (path.isDirectory()) {
            for (File file : path.listFiles()) {
                if (file.isFile()) {
                    set.add(new FileInfo(file.getName(), file.lastModified(), file.length()));
                }
            }
        }
        return set;
    }

    public static void main(String args[]) {
        Client client = new Client();
        Gson gson = new Gson();
		try {
            System.out.println("Connecting...");
            client.s = new Socket("localhost", Server.PORT);
            client.out = new ObjectOutputStream(client.s.getOutputStream());
            client.in = new ObjectInputStream(client.s.getInputStream());
            System.out.println("Finding files...");
            Set<FileInfo> message = getFiles(fileDirectory);
            System.out.println("Sending files...");
            client.out.writeObject(id);
            client.out.writeObject(gson.toJson(message));
            System.out.println("Files sent");
            try {
                message = gson.fromJson((String) client.in.readObject(), new TypeToken<Set<FileInfo>>() {}.getType());
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            System.out.println("Files to be backed up: " + message);

		} catch (UnknownHostException e) {
			System.out.println("Sock:" + e.getMessage());
		} catch (EOFException e) {
			System.out.println("EOF:" + e.getMessage());
		} catch (IOException e) {
			System.out.println("IO:" + e.getMessage());
		} finally {
            try {
			    if(client.s != null) {client.s.close();}
                if(client.in != null) {client.in.close();}
                if (client.out != null) {client.out.close();}
            }catch(IOException ioe) {
                ioe.printStackTrace();
			}
		}
	}
}
