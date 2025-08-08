package systemImp;

/**
 * Utility class for working with {@code PriorityList} objects. Provides methods
 * to merge two sorted priority lists while ensuring they are sorted using
 * natural ordering (Comparable) rather than a custom comparator.
 */
public class PriorityListUtils {
	public static <T extends Comparable<T>> PriorityList<T> mergePriorityLists(PriorityList<T> list1,
			PriorityList<T> list2) {
		if (!isSorted(list1) || !isSorted(list2)) {
			throw new IllegalArgumentException("One or both lists are not sorted using Comparable");
		}

		// Create a merged list with capacity equal to the sum of both lists
		PriorityList<T> mergedList = new PriorityList<>(list1.size() + list2.size(), false, null);

		int i = 0, j = 0;

		// Merge elements while maintaining sorted order
		while (i < list1.size() && j < list2.size()) {
			if (list1.get(i).compareTo(list2.get(j)) <= 0) {
				mergedList.add(list1.get(i++));
			} else {
				mergedList.add(list2.get(j++));
			}
		}

		// Add remaining elements from list1, if any
		while (i < list1.size()) {
			mergedList.add(list1.get(i++));
		}

		// Add remaining elements from list2, if any
		while (j < list2.size()) {
			mergedList.add(list2.get(j++));
		}

		return mergedList;
	}

	/**
	 * Checks whether a given {@code PriorityList} is sorted in natural order using
	 * {@code Comparable}.
	 *
	 * @param <T>  The type of elements stored in the priority list.
	 * @param list The priority list to check.
	 * @return {@code true} if the list is sorted in non-decreasing order,
	 *         {@code false} otherwise.
	 */
	private static <T extends Comparable<T>> boolean isSorted(PriorityList<T> list) {
		for (int i = 1; i < list.size(); i++) {
			if (list.get(i - 1).compareTo(list.get(i)) > 0) {
				return false;
			}
		}
		return true;
	}
}
