import java.io.*;

public class OTPOutputStream extends OutputStream {
    private final OutputStream outputStream;
    private final InputStream keyStream;

    public OTPOutputStream(OutputStream outputStream, InputStream keyStream) {
        this.outputStream = outputStream;
        this.keyStream = keyStream;
    }

    @Override
    public void write(int b) throws IOException {
        int keyByte = keyStream.read();
        if (keyByte == -1) {throw new IOException("Key stream out of data");}
        outputStream.write(b ^ keyByte);
    }

    @Override
    public void close() throws IOException {
        super.close();
        outputStream.close();
        keyStream.close();
    }
}