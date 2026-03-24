import java.io.Serializable;
import java.util.Objects;

public class FileInfo implements Serializable{
    private String fileName;
    private long lastModified;
    private long fileSize;

    public FileInfo(String fileName, long lastModified, long fileSize) {
        this.fileName = fileName;
        this.lastModified = lastModified;
        this.fileSize = fileSize;
    }

    public String getFileName() {
        return fileName;
    }
    public long getLastModified() {
        return lastModified;
    }
    public long getFileSize() {
        return fileSize;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FileInfo fileInfo = (FileInfo) o;
        return Objects.equals(fileName, fileInfo.fileName) && lastModified == fileInfo.lastModified && fileSize == fileInfo.fileSize;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fileName, lastModified, fileSize);
    }

    @Override
    public String toString() {
        return "FileInfo{" + 
                "fileName: '" + fileName + "\'" + 
                ", lastModified: " + lastModified +
                ", fileSize: " + fileSize +
                "}";
    }
}
