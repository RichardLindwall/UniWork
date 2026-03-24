import java.math.BigInteger;
import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import javax.crypto.Cipher;
import java.util.Arrays;

public class RSA {
    public static void main(String[] args) throws Exception {
        // Generate RSA key pair using Java API
        KeyPairGenerator keyGenerator = KeyPairGenerator.getInstance("RSA");
        keyGenerator.initialize(2048);
        KeyPair keyPair = keyGenerator.generateKeyPair();

        // Extract public and private keys
        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();

        // Convert keys to BigInteger components for manual RSA
        BigInteger N = publicKey.getModulus();
        BigInteger E = publicKey.getPublicExponent();
        BigInteger D = privateKey.getPrivateExponent();

        //Create the message to be encrypted
        String message = "Hello, this is a longer test message to verify everything works even with a slightly longer message.";
        byte[] messageBytes = message.getBytes();

        // Encrypt using Java API and PKCS1 padding
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encryptedMsg = cipher.doFinal(messageBytes);
        BigInteger C_java = new BigInteger(1, encryptedMsg); 
        System.out.println("Encrypted message (Java API): " + C_java);

        // Decrypt manually using BigInteger
        BigInteger decryptedManual = C_java.modPow(D, N);
        byte[] decryptedBytes = removePKCS1Padding(bigIntToArray(decryptedManual, 256));
        String manuallyDecrypted = new String(decryptedBytes);
        System.out.println("Decrypted message (Manual BigInteger): " + manuallyDecrypted);

        // Encrypt manually using BigInteger
        BigInteger M = addPKCS1Padding(messageBytes, 256);
        BigInteger C_manual = M.modPow(E, N);
        System.out.println("Encrypted message (Manual BigInteger): " + C_manual);

        // Decrypt using Java API
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedAPI = cipher.doFinal(bigIntToArray(C_manual, 256));
        String decryptedMessage = new String(decryptedAPI);
        System.out.println("Decrypted message (Java API): " + decryptedMessage);
    }

    //Function to add PKCS1 padding used for manual encryption
    private static BigInteger addPKCS1Padding(byte[] data, int blockSize) {
        byte[] padded = new byte[blockSize];
        //Header bytes
        padded[0] = 0x00; 
        padded[1] = 0x02; 
        SecureRandom random = new SecureRandom();
        // Fill padding with random nonzero bytes
        for (int i = 2; i < blockSize - data.length - 1; i++) {
            byte randByte = (byte) random.nextInt(256);
            while (randByte == 0) {
                randByte = (byte) random.nextInt(256);
            }
            padded[i] = randByte;
        }
        //Separator byte
        padded[blockSize - data.length - 1] = 0x00;
        //Copy message at the end
        System.arraycopy(data, 0, padded, blockSize - data.length, data.length);
        return new BigInteger(1, padded);
    }

    //Function to remove PKCS1 padding used for manual encryption
    private static byte[] removePKCS1Padding(byte[] paddedData) throws Exception {
        //Check header bytes
        if (paddedData[0] != 0x00 || paddedData[1] != 0x02) {
            throw new Exception("Invalid padding: Incorrect format");
        }
        // Locate the separator byte (0x00)
        int i = 2;
        while (i < paddedData.length && paddedData[i] != 0x00) {
            i++;
        }
        if (i >= paddedData.length) {
            throw new Exception("Invalid padding: No separator found");
        }
        //Extract actual message after the separator
        return Arrays.copyOfRange(paddedData, i + 1, paddedData.length);
    }

    //Function to convert BigInteger to byte array of specified size
    private static byte[] bigIntToArray(BigInteger bigInt, int size) {
        byte[] bytes = bigInt.toByteArray();
        if (bytes.length == size) {
            return bytes;
        } else if (bytes.length > size) {
            // Trim leading zero if needed
            return Arrays.copyOfRange(bytes, bytes.length - size, bytes.length);
        } else {
            // Pad with leading zeros
            byte[] padded = new byte[size];
            System.arraycopy(bytes, 0, padded, size - bytes.length, bytes.length);
            return padded;
        }
    }
}