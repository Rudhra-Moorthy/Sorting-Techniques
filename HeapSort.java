package sorting_techniques;

import java.util.Arrays;

public class HeapSort {

	public static void main(String[] args) {

		int[] arr = { 4, 1, 3, 2, 16, 9, 10, 14, 8, 7 };
		System.out.println("Before Heap Sort: ");
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

		System.out.println("\nAfter Heap Sort: ");
		heapSort(arr);
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

	}

	private static void heapSort(int[] arr) {
		int n = arr.length;
		// Construct max heap
		for (int i = n / 2 - 1; i >= 0; i--) {
			maxHeap(arr, n, i);
		}

		for (int i = n - 1; i > 0; i--) {
			int temp = arr[0];
			arr[0] = arr[i];
			arr[i] = temp;

			// Call max heap on the reduced heap
			maxHeap(arr, i, 0);
		}

	}

	private static void maxHeap(int[] arr, int n, int i) {

		int parent = i; // -> Initailize largest as a root
		int left = 2 * i + 1; // -> left child
		int right = 2 * i + 2; // -> Rigth child

		if (left < n && arr[parent] < arr[left]) {
			parent = left;
		}

		if (right < n && arr[parent] < arr[right]) {
			parent = right;
		}

		if (parent != i) {
			int temp = arr[i];
			arr[i] = arr[parent];
			arr[parent] = temp;

			// Recursively doing maxheap the affected substree
			maxHeap(arr, n, parent);
		}

	}

}
