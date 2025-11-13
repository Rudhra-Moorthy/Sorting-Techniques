package sorting_techniques;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {

		int[] arr = { 5, 6, 4, 8, 2, 9 };
		bubbleSort(arr);
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));
		
		System.out.println();
		String[] names = {"Ravi", "Anita", "Kiran", "Deepa", "Manoj", "Karthick"};
		bubbleSortString(names);
		Arrays.stream(names).forEach(name -> System.out.print(name + " "));;

	}

	// Using number
	private static void bubbleSort(int[] arr) {

		int n = arr.length;
		for (int i = 0; i < n - 1; i++) {
			int count = 0;
			
			System.out.println("Iteration: i -> " + i + "\nBefore Swapping: ");
			Arrays.stream(arr).forEach(x -> System.out.print(x + " "));
			for (int j = 0; j < n - i - 1; j++) {
				if(arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					count++;
				}
			}
			System.out.println("\nAfter Swapping: ");
			Arrays.stream(arr).forEach(x -> System.out.print(x + " "));
			System.out.println("\nSwapping Count: " + count + "\n");
		}

	}
	
	// Using String
	private static void bubbleSortString(String[] arr) {
		
		int n = arr.length;
		for(int i = 0; i < n - 1; i++) {
			for(int j = 0; j < n - i - 1; j++) {
				// Compares strings lexicographically.
				if(arr[j].compareToIgnoreCase(arr[j + 1]) > 0) {
					String temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		
	}

}
