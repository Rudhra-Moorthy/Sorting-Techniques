package sorting_techniques;

import java.util.Arrays;

// Time Compleixty -> O(n) & Soace complexity -> O(1).
// It is used when the elements in the array form range of 1 to N.

public class CyclicSort {

	public static void main(String[] args) {

		int[] arr = { 3, 4,  1, 5, 2 };
		sort(arr);
		System.out.println(Arrays.toString(arr));

	}

	private static void sort(int[] arr) {
		
		int i = 0;
		while(i < arr.length) {
			int correct = arr[i] - 1;
			if(arr[i] != arr[correct]) {
				swap(arr, i, correct);
			}
			else {
				i++;
			}
		}
		
	}

	private static void swap(int[] arr, int i, int correct) {

		int temp = arr[i];
		arr[i] = arr[correct];
		arr[correct] = temp;
		
	}

}
