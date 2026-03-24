import java.io.*;

public class OTPInputStream extends InputStream {
    private final InputStream inputStream;
    private final InputStream keyStream;

    public OTPInputStream(InputStream inputStream, InputStream keyStream) {
        this.inputStream = inputStream;
        this.keyStream = keyStream;
    }

    @Override
    public int read() throws IOException {
        int dataByte = inputStream.read();
        int keyByte = keyStream.read();
        if (dataByte == -1) {return -1;}
        if (keyByte == -1) {throw new IOException("Key stream out of data");}
        return dataByte ^ keyByte;
    }

    @Override
    public void close() throws IOException {
        super.close();
        inputStream.close();
        keyStream.close();
    }
}