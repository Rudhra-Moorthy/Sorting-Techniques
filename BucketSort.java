package sorting_techniques;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class BucketSort {

	public static void main(String[] args) {

		int[] arr = { 11, 9, 21, 8, 17, 19, 13, 1, 24, 12, 21, 22, 25, 34, 62, 23 };
		double[] arr1 = { 0.78, 0.17, 0.39, 0.26, 0.72, 0.94, 0.21, 0.12, 0.23, 0.68 };

		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));
		System.out.println();

		bucketSort(arr);
		System.out.println("\nAfter Bucket Sorting: ");
		Arrays.stream(arr).forEach(x -> System.out.print(x + " "));

		System.out.println("\nDouble Array: ");
		Arrays.stream(arr1).forEach(x -> System.out.print(x + " "));
		System.out.println();
		bucket(arr1);

		Arrays.stream(arr1).forEach(x -> System.out.print(x + " "));

	}

	// Bucket Sorting Algorithm -> Time Complexity O(n) and Space Complexity O(1)
	private static void bucketSort(int[] arr) {

		int globalMax = Arrays.stream(arr).max().getAsInt();
		int globalMin = Arrays.stream(arr).min().getAsInt();
		int range = globalMax - globalMin;
		int noOfBuckets = (int) Math.ceil(Math.sqrt(range));
		int bucketRange = Math.ceilDiv(range, noOfBuckets);

		System.out.println("\nGlobalMax: " + globalMax + "\nGlobalMin: " + globalMin + "\nRange: " + range
				+ "\nnoOfBuckets: " + noOfBuckets + "\nBucketRange: " + bucketRange);

		// Bucket Arrays
		@SuppressWarnings("unchecked")
		List<Integer>[] buckets = new List[noOfBuckets];

		// Associate a list with each index in the bucket
		for (int i = 0; i < noOfBuckets; i++) {
			buckets[i] = new LinkedList<>();
		}

		// Assign the numbers from Array to the proper bucket by using hash function
		for (int num : arr) {
			buckets[hash(num, bucketRange, noOfBuckets)].add(num);
		}

		// Sort buckets
		for (List<Integer> bucket : buckets) {
			insertionSort(bucket);
		}

		// Merge buckets to get sorted Array
		int idx = 0;
		for (List<Integer> bucket : buckets) {
			for (int num : bucket) {
				arr[idx++] = num;
			}
		}

	}

	// For small range data we can use Insertion sort because it is stable sorting
	// algorithm
	private static void insertionSort(List<Integer> bucket) {

		for (int i = 1; i < bucket.size(); i++) {
			int key = bucket.get(i);
			int j = i - 1;
			while (j >= 0 && bucket.get(j) > key) {
				bucket.set(j + 1, bucket.get(j));
				j--;
			}
			bucket.set(j + 1, key);
		}

	}

	// Hash function to find out the bucket Number
	private static int hash(int num, int bucketRange, int noOfBuckets) {

		int bucketNumber = num / bucketRange;
		if (bucketNumber == noOfBuckets) {
			bucketNumber--;
		}

		return bucketNumber;
	}

	private static void bucket(double[] arr) {

		int globalMax = (int) (Arrays.stream(arr).max().getAsDouble() * arr.length);
		int globalMin = (int) (Arrays.stream(arr).min().getAsDouble() * arr.length);
		int range = globalMax - globalMin;
		int noOfBuckets = (int) Math.ceil(Math.sqrt(range));
		int bucketRange = Math.ceilDiv(range, noOfBuckets);

		System.out.println("\nGlobalMax: " + globalMax + "\nGlobalMin: " + globalMin + "\nRange: " + range
				+ "\nnoOfBuckets: " + noOfBuckets + "\nBucketRange: " + bucketRange);

		// Bucket Arrays
		@SuppressWarnings("unchecked")
		List<Double>[] buckets = new List[noOfBuckets];

		// Associate a each index to a LinkedList
		for (int i = 0; i < noOfBuckets; i++) {
			buckets[i] = new LinkedList<>();
		}

		// Assign the arr values in to the respective bucket
		for (double num : arr) {
			buckets[hash((int) (num * arr.length), noOfBuckets, bucketRange)].add(num);
		}

		// Before sorting buckets...
		System.out.println("\nBefore Sorting Buckets: ");
		for (List<Double> bucket : buckets) {
			System.out.println(bucket);
		}

		// Use stable sorting algorithm to sort the bucket Arrays
		for (List<Double> bucket : buckets) {
			insertion(bucket);
		}

		System.out.println("\nAfter Sorting Buckets: ");
		for (List<Double> bucket : buckets) {
			System.out.println(bucket);
		}

		// Merge the buckets to an Array
		int idx = 0;
		for (List<Double> bucket : buckets) {
			for (Double num : bucket) {
				arr[idx++] = num;
			}
		}

	}

	// Insertion sort for decimal values
	private static void insertion(List<Double> bucket) {

		for (int i = 1; i < bucket.size(); i++) {
			Double key = bucket.get(i);
			int j = i - 1;
			while (j >= 0 && bucket.get(j) > key) {
				bucket.set(j + 1, bucket.get(j));
				j--;
			}

			bucket.set(j + 1, key);
		}

	}

}
