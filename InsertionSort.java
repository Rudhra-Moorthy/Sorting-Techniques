package sorting_techniques;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {

		int[] arr = { 2, 3, 5, 7, 9, 4, 11, 13 };
		insertionSort(arr);
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

	}

	private static void insertionSort(int[] arr) {

		int n = arr.length;
		for (int i = 1; i < n; ++i) {
			int key = arr[i];
			int j = i - 1;

			while (j >= 0 && arr[j] > key) {
				arr[j + 1] = arr[j];
				j -= 1;
			}

			arr[j + 1] = key;

		}
	}

}
