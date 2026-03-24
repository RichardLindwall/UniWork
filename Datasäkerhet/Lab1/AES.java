import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class AES {
    public static void main(String[] args) {
        try {
            //"Plain text"
            String keyHex1 = "0123456789abcdef";
            String ivHex1 = "0000000000000000";
            String encryptedHex1 = "1ff4ec7cef0e00d81b2d55a4bfdad4ba";

            //Convert strings to byte arrays
            byte[] key1 = keyHex1.getBytes();
            byte[] iv1 = ivHex1.getBytes();
            byte[] encryptedData1 = stringToByteArray(encryptedHex1);
            
            //Decrypt and print
            String decryptedText1 = decryptAES(encryptedData1, key1, iv1);
            System.out.println("Decrypted text: " + decryptedText1);

            //"Somewhat longer plain text with non-zero IV"
            String keyHex2 = "0011223344556677"; 
            String ivHex2 = "0123456789abcdef";
            String encryptedHex2 = "9e4816cc13810b8424d788fbcd4b006b31bf45f5f9191072820ae0a545500c966cf22afda1002466a78b7e4ddf02587f";

            //Convert strings to byte arrays
            byte[] key2 = keyHex2.getBytes();
            byte[] iv2 = ivHex2.getBytes();
            byte[] encryptedData2 = stringToByteArray(encryptedHex2);

            //Decrypt and print
            String decryptedText2 = decryptAES(encryptedData2, key2, iv2);
            System.out.println("Decrypted text: " + decryptedText2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    //Function to decrypt AES using PKCS5 padding
    public static String decryptAES(byte[] encryptedData, byte[] key, byte[] iv) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(iv);
        cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, ivParameterSpec);
        byte[] decryptedBytes = cipher.doFinal(encryptedData);
        return new String(decryptedBytes);
    }
    
    //Function to convert a string of hex values to byte array
    public static byte[] stringToByteArray(String string) {
        int length = string.length();
        byte[] data = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            data[i / 2] = (byte) ((Character.digit(string.charAt(i), 16) << 4)
                    + Character.digit(string.charAt(i + 1), 16));
        }
        return data;
    }
}
