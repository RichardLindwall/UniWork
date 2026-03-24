import java.security.MessageDigest;
import java.math.BigInteger;

public class task2bonus {
    public static void main(String[] args) throws Exception {
        String str = "2186248496729864";
        String hex = "5EB8E2AEFFCDB8BAC9E93236852706FA7B94424E";
        Secret s = new Secret();
        s.verifyPassword(str);
        System.out.println("password: " + str);
        System.out.println("secret: " + s.getSecret());
        String hash = hash(str);
        System.out.println("Hashing password with SHA-1: " + hash);
        System.out.println("hash equals hex? " + hex.equals(hash));
    }
    
    static public String hash(String str) throws Exception{
        String password = str;
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] hashBytes = md.digest(password.getBytes());
        String hash = new BigInteger(1, hashBytes).toString(16).toUpperCase();
        return hash;
    }
    
}
