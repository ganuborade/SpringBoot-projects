import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EachChar {
	public static void main(String[] args) {

//		Scanner sc=new Scanner(System.in);
		
//		//to count length
//		String s=sc.next();
//		 long count = Arrays.stream(s.split(""))
//		  .count();
//		 System.out.println(count);
		 
		//to  count each char 
//		String str="programming";
//		  Map<String, Long> collect = Arrays.stream(str.split(""))
//		  .collect(Collectors
//				  .groupingBy(Function.identity(),Collectors
//						  .counting()));
//		  
//		  System.out.println(collect);
			 
		 	//to print even num	  
//		int arr[]= {1, 2, 3, 4, 5, 6, 7, 8};
//		
//		  Arrays.stream(arr) .filter(n->n%2==0) .forEach(System.out::println);
		 
		//to print even num
//		  List<Integer> list2 =  Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
//		  list2.stream() .filter(n->n%2==0) .forEach(System.out::println);
		 
		//print square of even num
//		List<Integer> list =  Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
//		list.stream()
//		.filter(n->n%2==0)
//		.map(n->n*n)
//		.forEach(System.out::println);
		
		//convert strings to uppercase
//		List<String> names = Arrays.asList("java", "python", "oracle");	
//		names.stream()
//		.map(String::toUpperCase)
//		.forEach(System.out::println);
		
		//sum of list
//		List<Integer> list =  Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
//		int sum = list.stream()
//		.mapToInt(Integer::intValue)
//		.sum();
//		System.out.println(sum);
		
//		find max in list
		List<Integer> list = Arrays.asList(50, 10, 40, 20, 30);
		Optional<Integer> max = list.stream().max(Integer::compareTo);
//				.max((n1,n2)->n1.compareTo(n2));
//		
		System.out.println(max);
		
		//reverse the list
//		List<Integer> list = Arrays.asList(20,10, 30, 90,40);
//		
//		list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
		//remove duplicate
//		List<Integer> list = Arrays.asList(10, 20, 10, 30, 20, 40);
//		
//		list.stream().distinct().forEach(System.out::println);
		
		//to print 2nd num in list
//		Integer first = list.stream().skip(1).findFirst().orElse(null);
//		System.out.println(first);
		
		
		//find num start with 1
//		  List<Integer> list = Arrays.asList(10, 21, 15, 30, 12, 45);

//	        list.stream()
//	            .filter(n -> String.valueOf(n).startsWith("1"))
//	            .forEach(System.out::println);
		
		
		//print string length grater than 4
//		 List<String> names = Arrays.asList("Java", "Python", "SQL", "Spring");
		 
//		 names.stream().filter(n->n.length()>4).forEach(System.out::println);
		 
		
		//count names starts with A
//		List<String> names = Arrays.asList("Amit", "Rahul", "Anil", "Ajay", "John");
//		 long count = names.stream().filter(n->n.startsWith("A")).count();
//		 System.out.println(count);
		
		
		//print names by ,
//		List<String> names = Arrays.asList("Amit", "Rahul", "Anil", "Ajay", "John");
//		
//		String collect = names.stream().collect(Collectors.joining(","));
//		System.out.println(collect);
		
		//find duplicates
//		  List<Integer> list = Arrays.asList(10, 20, 10, 30, 20, 40,10,20);
//		  
//		  Set<Integer> set=new LinkedHashSet<>();
//		  
//		  list.stream().filter(n->!set.add(n)).distinct().forEach(System.out::println);
		
		//find second max in list
//		  List<Integer> list2 =  Arrays.asList(2, 7, 8 , 3, 1 ,4, 5, 6, 9);
//		  Integer first = list2.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
//		  
//		  System.out.println(first);
		  
		  
		  
		
	}
}
