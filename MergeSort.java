package sorting_techniques;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {

		int[] arr = { 7, 3, 9, 5, 4, 8, 0, 1 };
		int numberOfElements = arr.length;
		mergeSort(arr, numberOfElements);
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

	}

	private static void mergeSort(int[] arr, int numberOfElements) {
		
		if(numberOfElements < 2) {
			return;
		}
		
		// Find the middle position and create left and right partitions
		int mid = numberOfElements / 2;
		int[] leftArr = new int[mid];
		int[] rightArr = new int[numberOfElements - mid];
		
		// Fill up the partitions
		for(int i = 0; i < mid; i++) {
			leftArr[i] = arr[i];
		}
		
		for(int i = mid; i < numberOfElements; i++) {
			rightArr[i - mid] = arr[i];
		}
		
		// Apply merge sprt on the left partition
		mergeSort(leftArr, mid);
		
		// Apply merge sort on the right partition
		mergeSort(rightArr, numberOfElements - mid);
		
		// Finally merge the partitions
		mergeSort(arr, leftArr, rightArr, mid, numberOfElements - mid);


	}

	private static void mergeSort(int[] arr, int[] leftArr, int[] rightArr, int left, int right) {
		
		int i = 0, j = 0, k = 0;
		
		// Merge arrays based on smaller values
		while(i < left && j < right) {
			if(leftArr[i] <= rightArr[j]) {
				arr[k++] = leftArr[i++];
			}
			else {
				arr[k++] = rightArr[j++];
			}
		}
		
		// Fill out the remaining values if any
		while(i < left) {
			arr[k++] = leftArr[i++];
		}
		
		while(j < right) {
			arr[k++] = rightArr[j++];
		}
		
	}

}
