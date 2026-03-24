import java.net.*;

public class ClientInfo {
    private int id;
    private Socket socket;
    private int priv;

    public ClientInfo(int id, Socket socket, int priv) {
        this.id = id;
        this.socket = socket;
        this.priv = priv;
    }

    public int getClientId(){
        return id;
    }

    public Socket getSocket(){
        return socket;
    }

    public int getPrivilegeLevel(){
        return priv;
    }

    public void setPrivilegeLevel(int priv){
        this.priv = priv;
    }
}