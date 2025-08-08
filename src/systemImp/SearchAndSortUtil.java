package systemImp;

import java.util.Arrays;

/**
 * Utility class providing search and sorting algorithms using generic types.
 */
public class SearchAndSortUtil {

	/**
	 * Bidirectional linear search on an array. This recursive search checks both
	 * ends of the array simultaneously, reducing the number of comparisons needed.
	 *
	 * @param <T>   The type of elements stored in the array. Must implement
	 *              {@code Comparable<T>}.
	 * @param arr   The array to search in.
	 * @param key   The element to search for.
	 * @param left  The starting index from the left side.
	 * @param right The starting index from the right side.
	 * @param log   A {@code StringBuilder} to store search steps.
	 * @return The index of the key if found, otherwise -1.
	 */
	public static <T extends Comparable<T>> int bidirectionalLinearSearch(T[] arr, T key, int left, int right,
			StringBuilder log) {
		if (left > right) {
			return -1;
		}
		log.append("Checking index (left): " + left + ", value: " + arr[left] + "\n");
		if (arr[left].compareTo(key) == 0) {
			return left;
		}
		if (left != right) {
			log.append("Checking index (right): " + right + ", value: " + arr[right] + "\n");
			if (arr[right].compareTo(key) == 0) {
				return right;
			}
		}
		return bidirectionalLinearSearch(arr, key, left + 1, right - 1, log);
	}

	/**
	 * Bidirectional bubble sort on an array. This bubble sort moves both from left
	 * to right and right to left in each pass, improving efficiency compared to
	 * standard bubble sort.
	 *
	 * @param <T> The type of elements stored in the array. Implements
	 *            {@code Comparable<T>}.
	 * @param arr The array to sort.
	 * @return A log of swaps performed during sorting.
	 */
	public static <T extends Comparable<T>> String bidirectionalBubbleSort(T[] arr) {
		StringBuilder log = new StringBuilder();
		int start = 0, end = arr.length - 1;
		while (start < end) {
			for (int i = start; i < end; i++) {
				if (arr[i].compareTo(arr[i + 1]) > 0) {
					log.append("Swapped " + arr[i + 1] + " and " + arr[i] + ": ");
					swap(arr, i, i + 1);
					log.append(arrToString(arr) + "\n");
				}
			}
			end--;
			for (int i = end; i > start; i--) {
				if (arr[i].compareTo(arr[i - 1]) < 0) {
					log.append("Swapped " + arr[i - 1] + " and " + arr[i] + ": ");
					swap(arr, i, i - 1);
					log.append(arrToString(arr) + "\n");
				}
			}
			start++;
		}
		return log.toString();
	}

	/**
	 * Recursively sorts an array using bidirectional selection sort. This method
	 * finds the smallest and largest elements in the current range, swaps them to
	 * their correct positions, and then recursively sorts the remaining elements.
	 * 
	 * @param <T>   The type of elements in the array, which must be Comparable.
	 * @param arr   The array to be sorted.
	 * @param left  The left boundary of the current sorting range.
	 * @param right The right boundary of the current sorting range.
	 * @param log   A StringBuilder to record swap operations.
	 */
	public static <T extends Comparable<T>> void recursiveBidirectionalSelectionSort(T[] arr, int left, int right,
			StringBuilder log) {
		if (left >= right) {
			return;
		}
		int[] minMax = findMinMax(arr, left, right, left, right);
		int min = minMax[0], max = minMax[1];

		if (min != left) {
			swap(arr, min, left);
			log.append("Swapped " + arr[min] + " and " + arr[left] + ": ");
			log.append(arrToString(arr) + "\n");
			if (max == left) {
				max = min;
			}
		}
		if (max != right) {
			swap(arr, max, right);
			log.append("Swapped " + arr[max] + " and " + arr[right] + ": ");
			log.append(arrToString(arr) + "\n");
		}
		recursiveBidirectionalSelectionSort(arr, left + 1, right - 1, log);
	}

	/**
	 * Recursively finds the indices of the minimum and maximum elements inside a
	 * given range.
	 * 
	 * @param <T>   The type of elements in the array, which must be Comparable.
	 * @param arr   The array in which to find the min and max indices.
	 * @param left  The current index being checked.
	 * @param right The upper boundary of the range being checked.
	 * @param min   The index of the smallest element found so far.
	 * @param max   The index of the largest element found so far.
	 * @return An array of two integers, where index 0 is the minimum element index
	 *         and index 1 is the maximum element index.
	 */
	private static <T extends Comparable<T>> int[] findMinMax(T[] arr, int left, int right, int min, int max) {
		if (left > right) {
			return new int[] { min, max };
		}
		int newMin = arr[left].compareTo(arr[min]) < 0 ? left : min;
		int newMax = arr[left].compareTo(arr[max]) > 0 ? left : max;
		return findMinMax(arr, left + 1, right, newMin, newMax);
	}

	/**
	 * Swaps two elements in an array.
	 *
	 * @param <T> The type of elements in the array.
	 * @param arr The array in which the swap is performed.
	 * @param i   The index of the first element to swap.
	 * @param j   The index of the second element to swap.
	 */
	private static <T> void swap(T[] arr, int i, int j) {
		T temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}

	/**
	 * Converts an array to a string representation.
	 *
	 * @param <T> The type of elements in the array.
	 * @param arr The array to convert.
	 * @return A string representation of the array.
	 */
	private static <T> String arrToString(T[] arr) {
		StringBuilder result = new StringBuilder("[");
		for (int i = 0; i < arr.length; i++) {
			result.append(arr[i]);
			if (i < arr.length - 1) {
				result.append(", ");
			}
		}
		result.append("]");
		return result.toString();
	}
}
