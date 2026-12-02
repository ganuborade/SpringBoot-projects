import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EachCharactorCount {
    public static void main(String[] args) {
        String input1 = "programming";

        //each char frequency
        Map<String, Long> charCountMap = Arrays.stream(input1.split(""))
                .collect(Collectors.groupingBy(
                        Function.identity(), 
                        Collectors.counting()
                ));

        System.out.println(charCountMap);
        
        
        //second repeated char
    	String input="programming";
        Character og = input.chars()
        		.mapToObj(n->(char)n)
        		.filter(ch->input.indexOf(ch)!=input.lastIndexOf(ch))
        			.distinct()
        			.skip(1)
        			.findFirst()
        			.orElse(null);
    
    System.out.println(og);
    }
}
