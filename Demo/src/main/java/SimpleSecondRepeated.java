public class SimpleSecondRepeated {
    public static void main(String[] args) {

        String str = "programming";

        Character ch = str.chars()
            .mapToObj(c -> (char)c)
            .filter(c -> str.indexOf(c) != str.lastIndexOf(c))
            .distinct()
            .skip(1)
            .findFirst()
            .orElse(null);

        System.out.println(ch);
        
        Character ch2 = str.chars()
                .mapToObj(c -> (char)c)
                .filter(c -> str.indexOf(c) == str.lastIndexOf(c))
                .findFirst()
                .orElse(null);
        
        System.out.println(ch2);
    }
}