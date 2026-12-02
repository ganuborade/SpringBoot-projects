package collectionex;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyAndModifyText {
	public static void main(String[] args) {
		String inputFile = "C:\\Users\\ganub\\OneDrive\\Desktop\\sourse.txt";
		String outputFile = "C:\\Users\\ganub\\OneDrive\\Desktop\\destination.txt";

		// Open both reader and writer together
		try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
				BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

			String line;
			while ((line = reader.readLine()) != null) {
				// Convert each line to uppercase and write to the new file
				writer.write(line.toUpperCase());
				writer.newLine();
			}
			System.out.println("File copied and converted to uppercase!");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
