import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LengthOfString {

	public static void main(String[] args) {
//		List<String> words = List.of("apple", "banana", "cherry");
//
//		List<Integer> lengths = words.stream()
//		                             .map(String::length)
//		                             .toList(); // For Java 16+ (or use .collect(Collectors.toList()) for older versions)
//
//		System.out.println(lengths); // [5, 6, 6]

		String s="hello";
		System.out.println(s.chars().count());
	}
	
	
	
}
