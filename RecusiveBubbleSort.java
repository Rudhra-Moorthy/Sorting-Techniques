package sorting_techniques;

import java.util.Arrays;

// TC -> O(n^2) &  SC -> O(n)

public class RecusiveBubbleSort {

	public static void main(String[] args) {

		int[] arr = { 5, 1, 4, 2, 8 };
		int n = arr.length;

		bubbleSort(arr, n);
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

	}

	private static void bubbleSort(int[] arr, int n) {

		// base case
		if (n == 1) {
			return;
		}
		
		int count = 0;

		for (int i = 0; i < n - 1; i++) {
			if (arr[i] > arr[i + 1]) {
				int temp = arr[i];
				arr[i] = arr[i + 1];
				arr[i + 1] = temp;
				count++;
			}
		}
		
		// check if any swapping is occur or not
		if(count == 0) {
			return;
		}

		// Largest element is places at last respective position in an arr.
		// Recursive call
		bubbleSort(arr, n - 1);
	}

}
