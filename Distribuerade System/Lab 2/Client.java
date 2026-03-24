import java.net.*;
import java.util.Scanner;
import java.io.*;

public class Client {
    private Socket s;
    private DataInputStream in;
    private DataOutputStream out;
	public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        Client client = new Client();
		try {
            client.s = new Socket("localhost", Server.PORT);
            client.in = new DataInputStream(client.s.getInputStream());
            client.out = new DataOutputStream(client.s.getOutputStream());
            
            listenerThread thread = client.new listenerThread(client.in);
            thread.start();

            String message = null;
            while (true) {
                message = scan.nextLine();
                client.out.writeUTF(message);
                if(message.equalsIgnoreCase("exit")) {
                    thread.interrupt();
                    try {
                        thread.join();
                    } catch (InterruptedException ie) {
                        ie.printStackTrace();
                    }
                    break;
                }
            }
            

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
            scan.close();
		}
	}

    public class listenerThread extends Thread {
        DataInputStream in;

        public listenerThread(DataInputStream in) {
            this.in = in;
        }

        public void run () {
            try {
                String message;
                while (!interrupted()) {
                    message = in.readUTF();
                    System.out.println(message);
                }
            } catch (IOException ioe) {
                ioe.printStackTrace();
            }
        }

    }

    
}
