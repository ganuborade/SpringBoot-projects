import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Ex2 {

	public static void main(String[] args) {
		
		
//		String str="programming";
//		
//		Map<String, Long> collect = Arrays.stream(str.split(""))
//		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//	
//		System.out.println(collect);
//		
//		
//		
		String input = "programming";

        // 1. Count frequencies while preserving the original character order
        Map<Character, Long> frequencies = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new, // Maintains insertion order
                        Collectors.counting()
                ));

        // 2. Find the second character that has a count > 1
        Optional<Character> secondRepeated = frequencies.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .skip(1) // Skip the first repeated char ('r')
                .findFirst(); // Get the second repeated char ('g')

        secondRepeated.ifPresent(System.out::println); // Outputs: g
	}

}
