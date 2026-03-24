import java.net.*;
import java.util.concurrent.ConcurrentHashMap;
import java.io.*;

public class Server {
	public static final int PORT = 5135;
	private static int idCounter = 0;
	private static ConcurrentHashMap<Integer, ClientInfo> map = new ConcurrentHashMap<Integer, ClientInfo>();

	public static void main(String args[]) {
		Server server = new Server();
        ServerSocket listenSocket = null;
		try {
			listenSocket = new ServerSocket(PORT);
			while(true){
				Socket socket = listenSocket.accept();
				int id = ++idCounter;
				ClientInfo newClient = new ClientInfo(id, socket, 0);
				if (id == 1) newClient.setPrivilegeLevel(1);
				map.put(id, newClient);
				System.out.println("New client connected with id " + id);
				Connection con = server.new Connection(socket, newClient);
                con.start();
			}
		} catch (IOException e) {
			System.out.println("Listen :" + e.getMessage());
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

	class Connection extends Thread {
		DataInputStream in;
		DataOutputStream out;
		Socket clientSocket;
		ClientInfo client;
		int clientid;
	
		public Connection(Socket aClientSocket, ClientInfo client) {
			clientSocket = aClientSocket;
			this.client = client;
			try {
			in = new DataInputStream(clientSocket.getInputStream());
			out = new DataOutputStream(clientSocket.getOutputStream());
			}catch(IOException ioe) {
				ioe.printStackTrace();
			}
		}
	
		public void broadcast(String message, int senderId) {
			for (ClientInfo client : map.values()) {
				if (client.getPrivilegeLevel() != 2) {
					if (senderId != 0) {
						try {
							DataOutputStream tempOut = new DataOutputStream(client.getSocket().getOutputStream());
							tempOut.writeUTF(senderId + ": " + message);
						} catch (IOException ioe) {
							ioe.printStackTrace();
						}
					} else {
						try {
							DataOutputStream tempOut = new DataOutputStream(client.getSocket().getOutputStream());
							tempOut.writeUTF(message);
						} catch (IOException ioe) {
							ioe.printStackTrace();
						}
					}
				}
			}
		}

		public void removeClient(int id) {
			map.remove(id);
		}
	
		public void run() {
			try {
				out.writeUTF("Successfully connected with id " + client.getClientId());
				clientid = client.getClientId();
				while(true){
					String message = in.readUTF();
					int id = client.getClientId();
					if (message.equalsIgnoreCase("exit")){
						out.writeUTF("You've disconnected from the server.");
						System.out.println("Client " + id +  " disconnected.");
						removeClient(id);
						break;
					} else if (client.getPrivilegeLevel() == 2) {
						continue;
					} else if (message.startsWith("/whisper ")) {
						String[] string = message.split(" ", 3);
                		if (string.length < 3) {
                    		out.writeUTF("Invalid whisper command. Use /whisper <id> <message>");
                    		continue;
                		}
                		try {
                    		int recId = Integer.parseInt(string[1]); 
                    		String whisperMessage = string[2]; 
                    		ClientInfo receiver = map.get(recId);
                    		if (receiver != null && receiver.getPrivilegeLevel() != 2) {
                        		DataOutputStream recOut = new DataOutputStream(receiver.getSocket().getOutputStream());
                        		recOut.writeUTF("(Private) " + id + ": " + whisperMessage);
                        		out.writeUTF("(Private to " + recId + ") " + whisperMessage);
                    		} else {
                        		out.writeUTF("Client with ID " + recId + " does not exist.");
                    		}
                		} catch (NumberFormatException e) {
                    		out.writeUTF("Invalid receiver ID. Please use a valid integer ID.");
                		}
					} else if (message.startsWith("/ban ") && client.getPrivilegeLevel() == 1) {
						String[] string = message.split(" ", 3);
						if (string.length < 2) {
                    		out.writeUTF("Invalid ban command. Use /ban <id>");
                    		continue;
                		}
						try {
                    		int recId = Integer.parseInt(string[1]);
                    		ClientInfo receiver = map.get(recId);
                    		if (receiver != null && receiver.getPrivilegeLevel() < 1) {
								receiver.setPrivilegeLevel(2);
								out.writeUTF("Successfully banned user with ID " + recId + ".");
                    		} else {
                        		out.writeUTF("Client with ID " + recId + " does not exist or cannot be banned.");
                    		}
                		} catch (NumberFormatException e) {
                    		out.writeUTF("Invalid receiver ID. Please use a valid integer ID.");
                		}
					} else if (message.startsWith("/promote ") && client.getPrivilegeLevel() == 1) {
						String[] string = message.split(" ", 3);
						if (string.length < 2) {
                    		out.writeUTF("Invalid promotion command. Use /promote <id>");
                    		continue;
                		}
						try {
                    		int recId = Integer.parseInt(string[1]);
                    		ClientInfo receiver = map.get(recId);
                    		if (receiver != null && receiver.getPrivilegeLevel() < 1) {
								receiver.setPrivilegeLevel(1);
								out.writeUTF("Successfully promoted user with ID " + recId + ".");
                    		} else {
                        		out.writeUTF("Client with ID " + recId + " does not exist or cannot be promoted.");
                    		}
                		} catch (NumberFormatException e) {
                    		out.writeUTF("Invalid receiver ID. Please use a valid integer ID.");
                		}
					} else {
						broadcast(message, id);
					}
				}
			} catch (EOFException e) {
				System.out.println("EOF:" + e.getMessage());
			} catch (IOException e) {
				System.out.println("IO:" + e.getMessage());
			} finally {
				try {
					broadcast("Client " + clientid + " has disconnected.", 0);
					clientSocket.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
	
		}
	}
}

