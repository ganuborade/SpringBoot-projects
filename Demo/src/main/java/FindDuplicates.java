import java.util.Arrays;
import java.util.List;

public class FindDuplicates {
	public static void main(String[] args) {
		int[] arr = { 4, 3, 2, 7, 8, 2, 3, 1, 4 };
			
		System.out.println("Duplicate elements found using manual comparison:");

		// Loop through each element
		for (int i = 0; i < arr.length; i++) {

			// Look ahead to check if the current element appears again
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {

					// Optional: Avoid printing the same duplicate multiple times
					// Check if we already found this duplicate earlier in the array
					boolean alreadyPrinted = false;
					for (int k = 0; k < i; k++) {
						if (arr[k] == arr[i]) {
							alreadyPrinted = true;
							break;
						}
					}

					if (!alreadyPrinted) {
						System.out.println(arr[i]);
					}
					break; // Stop looking for the current duplicate to save steps
				}
			}
		}
	}
}
