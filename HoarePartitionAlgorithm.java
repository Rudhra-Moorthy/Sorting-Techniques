package sorting_techniques;

import java.util.Arrays;

public class HoarePartitionAlgorithm {

	public static void main(String[] args) {

		int[] arr = { 5, 3, 8, 4, 2, 7, 1, 10 };
		quickSort(arr, 0, arr.length - 1);
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

	}

	private static void quickSort(int[] arr, int begin, int end) {
		
		if(begin < end) {
			int partition = hoarePartition(arr, begin, end);
			
			// On left subarray
			quickSort(arr, begin, partition);
			
			// On Right Array
			quickSort(arr, partition + 1, end);
		}
		
	}

	private static int hoarePartition(int[] arr, int begin, int end) {

		int pivot = arr[begin];
		int i = begin - 1, j = end + 1;

		while (true) {

			// find the next element larger than pivot
			do {
				i++;
			} while (arr[i] < pivot);

			// find the next element smaller than pivot
			do {
				j--;
			} while (arr[j] > pivot);

			// If the two pointers cross each other -> no swappping is required
			if (i >= j) {
				return j;
			}

			// Swap larger and smaller elements
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;

		}

	}

}
