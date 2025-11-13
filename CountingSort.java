package sorting_techniques;

import java.util.Arrays;

public class CountingSort {

	public static void main(String[] args) {

		int[] arr = { 5, 2, 5, 5, 3, 1, 2, 5, 1, 5, 0, 5, 3, 1, 5, 2, 2, 2 };
		int[] sort = countingSort(arr);

		Arrays.stream(sort).forEach(x -> System.out.print(x + " "));

	}

	// Algorithm for Counting Sort
	private static int[] countingSort(int[] arr) {

		int max = Arrays.stream(arr).max().getAsInt();
		int min = Arrays.stream(arr).min().getAsInt();

		int range = max - min + 1;

		// To create temporary array or Auxiliary Array to store the cout of the
		// elements
		int[] count = new int[range];

		// Auxiliary to store the resultatnt sorted Array
		int[] output = new int[arr.length];

		// Store the count of each element
		for (int j : arr) {
			count[j]++;
		}

		/*
		 * change count[i] so that count[i] now contains actual position of this
		 * character in output Array.
		 */
		for (int i = 1; i < count.length; i++) {
			count[i] += count[i - 1];
		}

		

		// Build the output Array -> To make it stable by operating from the end
		for (int i = arr.length - 1; i >= 0; i--) {

			int v = arr[i];
			output[count[v] - 1] = v;
			count[v]--;

		}
		
		Arrays.stream(count).forEach(x -> System.out.print(x + " "));
		System.out.println();
		return output;

	}

}
