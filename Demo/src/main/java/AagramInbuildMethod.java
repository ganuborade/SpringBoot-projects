import java.util.Arrays;

public class AagramInbuildMethod {

	public static boolean isAnagramStream(String str1, String str2) {
	   
	    if (str1.length() != str2.length()) return false;

	    
	    char[] charArray1 = str1.toLowerCase().toCharArray();
        char[] charArray2 = str2.toLowerCase().toCharArray();

       
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

    
        return Arrays.equals(charArray1, charArray2);
	
	}

	public static void main(String[] args) {
		System.out.println(isAnagramStream("anagram", "nagaram")); // Output: true
		System.out.println(isAnagramStream("rat", "car")); // Output: false
	}
}
