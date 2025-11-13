package sorting_techniques;

import java.util.Arrays;

public class RadixSort {

	public static void main(String[] args) {

		int[] arr = { 4, 800, 1, -5, 3, -9, 13 };
		System.out.println("Before Radix Sort: ");
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

		radixSort(arr);
		System.out.println("\n\nAfter Radix Sort: ");
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

	}

	private static void radixSort(int[] arr) {

		boolean isNegative = false;
		for (int i : arr) {
			if (i < 0) {
				isNegative = true;
				break;
			}
		}

		int min = 0;
		if (isNegative) {
			min = Arrays.stream(arr).min().getAsInt();
			for (int i = 0; i < arr.length; i++) {
				arr[i] -= min;
			}
		}

		// Get Maximum element -> Which express no of times to iterate over an arr
		int max = Arrays.stream(arr).max().getAsInt();

		// Apply Counting Sort to sort elemenst based on the place value
		for (int place = 1; max / place > 0; place *= 10) {
			countingSort(arr, place);
		}

		// To get back the original array values
		for (int i = 0; i < arr.length; i++) {
			arr[i] += min;
		}

	}

	private static void countingSort(int[] arr, int place) {

		int[] output = new int[arr.length];
		int[] count = new int[10];
		Arrays.fill(count, 0);

		// Store the count of the occurences
		for (int i = 0; i < arr.length; i++) {
			count[(arr[i] / place) % 10]++;
		}
		
		// Store the prefix sum
		for(int i = 1; i < count.length; i++) {
			count[i] += count[i - 1];
		}
		
		// Build the output array
		for(int i = arr.length - 1; i >= 0; i--) {
			output[count[(arr[i]/place) % 10]-- - 1] = arr[i];
		}
		
		// Copy the output array to the original array
		for(int i = 0; i < output.length; i++) {
			arr[i] = output[i];
		}

	}

}
