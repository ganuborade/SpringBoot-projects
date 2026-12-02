import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class IOStreamEx {

	  public static void main(String[] args) {
		  try (
		              BufferedReader br =
		                  new BufferedReader(new FileReader("C:\\Users\\ganub\\OneDrive\\Desktop\\source.txt"));
		  BufferedWriter bw =
		                  new BufferedWriter(new FileWriter("destination.txt"))
		          ) {
		  String line;
		  while ((line = br.readLine()) != null) {
		                  bw.write(line);
		                  bw.newLine();
		              }
		  System.out.println("File copied successfully");
		  } catch (IOException e) {
		              e.printStackTrace();
		          }
		      }

	

}
