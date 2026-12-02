import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Ex4 {

	public static void main(String[] args) {
		
		String s="programming";
		
		Map<String, Long> collect = Arrays.stream(s.split(""))
				.collect(Collectors.groupingBy(Function.identity()
						,Collectors.counting()));
		
		System.out.println(collect);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		Integer []arr= {34,76,1,3,8,59};
		
//		int []arr= {34,76,1,3,8,59};
//		
//		Arrays.stream(arr).boxed().sorted(Collections.reverseOrder()).forEach(System.out::println);;
		
		
	}
}
