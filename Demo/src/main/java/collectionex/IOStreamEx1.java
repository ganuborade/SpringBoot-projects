package collectionex;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class IOStreamEx1 {

	
	public static void main(String[] args) throws IOException {


		FileInputStream inputStream = new FileInputStream(new File("C:\\Users\\ganub\\OneDrive\\Desktop\\input.txt"));
		
		byte[] bytes = inputStream.readAllBytes();
		
		for (int i = 0; i < bytes.length; i++) {
			System.out.print((char)bytes[i]);
		}
		
		
		FileOutputStream outputStream=new FileOutputStream(new File("C:\\Users\\ganub\\OneDrive\\Desktop\\output.txt"));
		String data="java is best";
		
		byte[] bytes1 = data.getBytes();
		
		for (int i = 0; i < bytes1.length; i++) {
			outputStream.write(bytes1[i]);
		}
		System.out.println();
		
		System.out.println("data write successfully");
		outputStream.close();
	}
}
