import java.io.*;
import java.net.*;
import java.util.*;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

public class Server {
	public static final int PORT = 5135;
    private static Map<String, Set<FileInfo>> map = new HashMap<String, Set<FileInfo>>();

    private static Set<FileInfo> findNewFiles(String id, Set<FileInfo> files) {
        Set<FileInfo> newFiles = new HashSet<FileInfo>();
        Set<FileInfo> serverFiles = map.getOrDefault(id, new HashSet<FileInfo>());
        for (FileInfo fileInfo : files) {
            if (!serverFiles.contains(fileInfo)) {
                newFiles.add(fileInfo);
            }
        }
        map.put(id, files);
        return newFiles;
    }

    public static void main(String args[]) {
        ServerSocket listenSocket = null;
        Gson gson = new Gson();
		try {
			listenSocket = new ServerSocket(PORT);
			while(true){
                System.out.println("Waiting for new requests...");
				Socket socket = listenSocket.accept();
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
				ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                System.out.println("Reading request id...");
                String id = (String) in.readObject();
                System.out.println("Reading request files...");
                String filesJson = (String) in.readObject();
                Set<FileInfo> files = gson.fromJson(filesJson, new TypeToken<Set<FileInfo>>() {}.getType());
                System.out.println("Comparing files...");
                Set<FileInfo> newFiles = findNewFiles(id, files);
                String message = gson.toJson(newFiles);
                System.out.println("Responding with list of files in need of replacement");
                out.writeObject(message);
			}
		} catch (IOException e) {
			System.out.println("Listen :" + e.getMessage());
		} catch (ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
			if (listenSocket != null){
		        try {
			        listenSocket.close();
			    }catch(IOException ioe) {
			        ioe.printStackTrace();
		        }
			}
		}
	}
}
