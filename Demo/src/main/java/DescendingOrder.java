import java.util.Arrays;
import java.util.Collections;

public class DescendingOrder {
    public static void main(String[] args) {
        Integer[] numbers = {5, 2, 8, 1, 9};

        Arrays.stream(numbers)
                .sorted(Collections.reverseOrder())
                .forEach(System.out::println);
//                .toArray(Integer[]::new);

//        System.out.println(Arrays.toString(sorted)); // Output: [9, 8, 5, 2, 1]
    }
}


//for primitive 
// public class DescendingOrder {
//    public static void main(String[] args) {
//        int[] numbers = {5, 2, 8, 1, 9};
//
//        Arrays.stream(numbers)
//                .boxed() // Converts int to Integer
//                .sorted(Collections.reverseOrder())
//                .mapToInt(Integer::intValue) // Converts Integer back to int
//                .forEach(System.out::println);
//                
//
//    }
//}
