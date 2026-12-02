package collectionex;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class IoStreamex2Readerwriter {

	public static void main(String[] args) throws IOException {

//		FileReader reader = new FileReader(new File("C:\\Users\\ganub\\OneDrive\\Desktop\\input.txt"));
//	
//		int ch;
//		while((ch=reader.read())!=-1)
//		{
//			System.out.print((char)ch);
//		}
//	
//		reader.close();
//		
//		FileWriter writer=new FileWriter(new File("C:\\Users\\ganub\\OneDrive\\Desktop\\output.txt"));
//	
//		String data="new tiger";
//		writer.write(data);
//		System.out.println("file write done");
//	
//		writer.close();

//		byte[] allBytes = Files.readAllBytes(Path.of("C:\\Users\\ganub\\OneDrive\\Desktop\\input.txt"));
//		
//		for(byte b: allBytes) {
//			System.out.print((char)b);
//		}

//		String s="new tiger";
//		
//		Files.writeString(Path.of("C:\\Users\\ganub\\OneDrive\\Desktop\\output.txt"), s);

		byte[] allBytes1 = Files.readAllBytes(Path.of("C:\\Users\\ganub\\OneDrive\\Desktop\\dp.jpeg"));
//		
//		
		Files.write(Path.of("C:\\Users\\ganub\\OneDrive\\Desktop\\output.jpeg"),allBytes1);
		
		System.out.println("done");

	}
}
