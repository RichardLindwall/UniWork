import java.util.Random;
import java.io.*;

public class OTPStreamTest {
    public static void main(String[] args) throws IOException {
        String originalMessage = "message";
        System.out.println("Original message: " + originalMessage);

        //Generate a random key stream the same size as the message
        byte[] key = new byte[originalMessage.length()];
        new Random().nextBytes(key);
        System.out.println("key: " + new String(key));

        //Write the key to two ByteArrayInputStreams for later use
        ByteArrayInputStream keyStream1 = new ByteArrayInputStream(key);
        ByteArrayInputStream keyStream2 = new ByteArrayInputStream(key);

        //Encrypt the message
        ByteArrayOutputStream encryptedOutput = new ByteArrayOutputStream();
        try (OTPOutputStream otpOut = new OTPOutputStream(encryptedOutput, keyStream1)) {
            otpOut.write(originalMessage.getBytes());
        }
        byte[] encryptedData = encryptedOutput.toByteArray();
        System.out.println("Encrypted data: " + new String(encryptedData));

        //Decrypt the message
        ByteArrayInputStream encryptedInput = new ByteArrayInputStream(encryptedData);
        ByteArrayOutputStream decryptedOutput = new ByteArrayOutputStream();
        try (OTPInputStream otpIn = new OTPInputStream(encryptedInput, keyStream2)) {
            int byteRead;
            while ((byteRead = otpIn.read()) != -1) {
                decryptedOutput.write(byteRead);
            }
        }
        String decryptedMessage = decryptedOutput.toString();
        System.out.println("Decrypted message: " + decryptedMessage);

        //Check if the decrypted message matches the original
        if (originalMessage.equals(decryptedMessage)) {
            System.out.println("Decryption successful: Messages match.");
        } else {
            System.out.println("Decryption failed: Messages do not match.");
        }
    }
}
