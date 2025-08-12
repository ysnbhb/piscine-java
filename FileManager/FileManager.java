
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class FileManager {

    public static void createFile(String fileName, String content) throws IOException {
        File file = new File(fileName);
        file.createNewFile();
         try (OutputStream inputStream = new FileOutputStream(file)) {
            inputStream.write(content.getBytes());
            inputStream.close();
        }
    }

    public static String getContentFile(String fileName) throws IOException {
        try (InputStream inputStream = new FileInputStream(fileName)) {
            int data;
            byte[] buffer = new byte[4096];
            String content = "";
            while ((data = inputStream.read(buffer)) != -1) {
                content += new String(buffer);
            }
            inputStream.close();
            return content;
        }
    }

    public static void deleteFile(String fileName) {
        File file = new File(fileName);
        file.deleteOnExit();
    }
}
