public class AnagramCheck {
	public static boolean isAnagram(String str1, String str2) {
		// Step 1: Check lengths
		if (str1.length() != str2.length()) {
			return false;
		}

		// Step 2: Frequency array for ASCII characters
		int[] charCounts = new int[256];

		// Step 3: Populate counts manually
		for (int i = 0; i < str1.length(); i++) {
			charCounts[str1.charAt(i)]++;
			charCounts[str2.charAt(i)]--;
		}

		// Step 4: Check if any character count is non-zero
		for (int count : charCounts) {
			if (count != 0) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		System.out.println(isAnagram("anagram", "nagaram")); // Output: true
		System.out.println(isAnagram("rat", "car")); // Output: false
	}
}
