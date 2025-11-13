package sorting_techniques;

import java.util.Arrays;

// Time Complexity -> O(n^2) & Space Complexity -> O(1)

public class SelectionSort {

	public static void main(String[] args) {

		int[] arr = { 7, 4, 5, 9, 8, 2, 1 };
		System.out.println("Before Selection Sort: ");
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));
		System.out.println();
		selectionSort(arr);

		System.out.println("\nAfter Selection Sort: ");
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

	}

	private static void selectionSort(int[] arr) {

		int n = arr.length;

		for (int i = 0; i < n; i++) { // Move the boundary one by one towards unsorted subarray

			int min_idx = i; // -> let be a pointer for minimum element in an unsorted subarray

			for (int j = i + 1; j < n; j++) {

				if (arr[min_idx] > arr[j]) {
					min_idx = j;
				}

			}

			System.out.println("\nIteration: i -> " + i + "\nMinimum Element Index: " + min_idx
					+ " -> Swapping the indices of " + i + " and " + min_idx + "\nBefore Swapping: ");
			Arrays.stream(arr).forEach(x -> System.out.print(x + " "));
			System.out.println("\nAfter Swapping: ");

			// Swap the selected one and min one
			int temp = arr[min_idx];
			arr[min_idx] = arr[i];
			arr[i] = temp;

			Arrays.stream(arr).forEach(x -> System.out.print(x + " "));
			System.out.println("\n");

		}

	}

}
