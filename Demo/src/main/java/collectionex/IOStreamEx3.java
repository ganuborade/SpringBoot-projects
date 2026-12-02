package collectionex;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class IOStreamEx3 {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\ganub\\OneDrive\\Desktop\\data.bin";

        // 1. Write raw bytes to the file
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePath))) {
            String message = "Saving raw bytes with BufferedOutputStream!";
            bos.write(message.getBytes());
            System.out.println("Bytes written successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 2. Read raw bytes back from the file
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(filePath))) {
            int singleByte;
            System.out.print("Read content: ");
            while ((singleByte = bis.read()) != -1) {
                System.out.print((char) singleByte);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
