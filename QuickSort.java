package sorting_techniques;

import java.util.Arrays;

public class QuickSort {

	public static void main(String[] args) {

		int[] arr = { 4, 9, 2, 5, 7, 1, 6, 8, 3 };
		int n = arr.length;

		quickSort(arr, 0, n - 1);
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

	}

	// Quick Sort function
	private static void quickSort(int[] arr, int begin, int end) {

		if (begin < end) {

			// Find the partition
			int partition = hoarePartition(arr, begin, end);

			// Quick sort on left part
			quickSort(arr, begin, partition);

			// Quick sort on right part
			quickSort(arr, partition + 1, end);

		}

	}

	/*
	 * Hoare's Partition Algorithm 
	 * Time complexity -> O(n) & Space Complexity -> O(1)
	 */
	private static int hoarePartition(int[] arr, int begin, int end) {

		int pivot = arr[begin];
		int i = begin - 1, j = end + 1;

		while (true) {

			do {
				i++;
			} while (arr[i] < pivot);

			do {
				j--;
			} while (arr[j] > pivot);

			if (i >= j) {
				return j;
			}

			swap(arr, i, j);

		}

	}

	/* 
	 * Lomuto's Partition Algorithm
	 * Time Complexity -> O(n*log n) & Space Complexity -> O(n), O(log n) => best case 
	 * 
	 */
	public static int lomutoPartition(int[] arr, int begin, int end) {

		int pivot = arr[end];
		int i = begin - 1;

		/*
		 * Traverse the arr from begin to end and move all smaller the elements to the
		 * left side. Elements from the low to i are smaller after every iteration
		 * 
		 */
		for (int j = begin; j < end; j++) {
			if (arr[j] < pivot) {
				i++;
				swap(arr, i, j);
			}
		}

		// Move the pivot after the smallest elements and returns its position
		swap(arr, i + 1, end);

		return i + 1;
	}

	// Swap function
	private static void swap(int[] arr, int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}

}
