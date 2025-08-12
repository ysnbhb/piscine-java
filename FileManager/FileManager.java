
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;

public class FileManager {

    public static void createFile(String fileName, String content) throws IOException {
        File file = new File(fileName);

        if (file.createNewFile()) {
            System.out.println("File created: " + fileName);
        } else {
            System.out.println("File already exists: " + fileName);
        }
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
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
