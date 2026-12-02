package collectionex;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SimpleTextExample {
	public static void main(String[] args) {
		String filePath = "C:\\Users\\ganub\\OneDrive\\Desktop\\output.txt";

		// 1. Writing text to a file
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
			writer.write("Hello, this is line 1.");
			writer.newLine(); // Adds a line break
			writer.write("BufferedWriter makes writing text fast.");
			System.out.println("File written successfully!");
		} catch (IOException e) {
			e.printStackTrace();
		}

		String filePath1 = "C:\\Users\\ganub\\OneDrive\\Desktop\\input.txt";
		// 2. Reading text from the file
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath1))) {
			String line;
			System.out.println("\nReading file content:");
			while ((line = reader.readLine()) != null) {
				System.out.println(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
