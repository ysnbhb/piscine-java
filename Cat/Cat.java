
import java.io.*;

public class Cat {

    public static void cat(String[] args) throws IOException {
        for (String filename : args) {
            InputStream inputStream = new FileInputStream(filename);
            int data;
            while ((data = inputStream.read()) != -1) {
                System.out.println(data);
            }
            inputStream.close();
        }
    }
}
