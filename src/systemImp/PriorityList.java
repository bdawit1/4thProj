package systemImp;

import java.util.Comparator;

/**
 * A generic Priority List that maintains elements in sorted order. Supports
 * both natural ordering (Comparable) and custom ordering (Comparator).
 *
 * @param <T> The type of elements stored in the list. Must implement
 *            Comparable<T>.
 */
public class PriorityList<T extends Comparable<T>> {
	private final T[] data; // Array to store elements
	private int size; // Number of elements in the list
	private final boolean useComparator; // If true, use custom Comparator for ordering
	private final Comparator<T> comparator; // Custom comparator for sorting elements

	/**
	 * Constructs a PriorityList with a specified capacity.
	 *
	 * @param capacity      The maximum number of elements the list can hold.
	 * @param useComparator If true, uses the provided comparator for sorting;
	 *                      otherwise, relies on natural ordering.
	 * @param comparator    The custom comparator to use if useComparator is true.
	 * @throws IllegalArgumentException if capacity is less than 1.
	 */
	@SuppressWarnings("unchecked")
	public PriorityList(int capacity, boolean useComparator, Comparator<T> comparator) {
		if (capacity < 1) {
			throw new IllegalArgumentException("Capacity must be at least 1");
		}
		this.data = (T[]) new Comparable[capacity];
		this.size = 0;
		this.useComparator = useComparator;
		this.comparator = comparator;
	}

	/**
	 * Returns the number of elements currently in the list.
	 *
	 * @return The number of elements in the list.
	 */
	public int size() {
		return size;
	}

	/**
	 * Checks if the list is full.
	 *
	 * @return true if the list is at maximum capacity, false otherwise.
	 */
	public boolean isFull() {
		return size == data.length;
	}

	/**
	 * Checks if the list is empty.
	 *
	 * @return true if the list has no elements, false otherwise.
	 */
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * Retrieves an element at a specified index.
	 *
	 * @param index The index of the element to retrieve.
	 * @return The element at the specified index.
	 * @throws IndexOutOfBoundsException if the index is out of bounds.
	 */
	public T get(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index out of bounds: " + index);
		}
		return data[index];
	}

	/**
	 * Compares two elements using either the natural ordering or a custom
	 * comparator.
	 *
	 * @param a The first element to compare.
	 * @param b The second element to compare.
	 * @return A negative integer, zero, or a positive integer if a is less than,
	 *         equal to, or greater than b.
	 */
	private int compare(T a, T b) {
		return useComparator ? comparator.compare(a, b) : a.compareTo(b);
	}

	/**
	 * Finds the insertion point for an element using binary search.
	 *
	 * @param item The item to locate an insertion point for.
	 * @return The index where the item should be inserted to maintain sorted order.
	 */
	public int binarySearchInsertionPoint(T item) {
		int left = 0, right = size - 1;
		while (left <= right) {
			int mid = left + (right - left) / 2;
			if (compare(data[mid], item) < 0) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return left;
	}

	/**
	 * Adds an element to the list while maintaining sorted order.
	 *
	 * @param item The element to add.
	 * @throws IllegalStateException if the list is full.
	 */
	public void add(T item) {
		if (isFull()) {
			throw new IllegalStateException("Priority List is full");
		}
		int insertIndex = binarySearchInsertionPoint(item);
		for (int i = size; i > insertIndex; i--) {
			data[i] = data[i - 1];
		}
		data[insertIndex] = item;
		size++;
	}

	/**
	 * Finds an element in the list using binary search.
	 *
	 * @param item The item to search for.
	 * @return The index of the item if found, otherwise -1.
	 */
	public int binarySearchFind(T item) {
		int left = 0, right = size - 1;
		while (left <= right) {
			int mid = left + (right - left) / 2;
			int comp = compare(data[mid], item);
			if (comp == 0) {
				return mid;
			} else if (comp < 0) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return -1;
	}

	/**
	 * Removes an element from the list if it exists.
	 *
	 * @param item The item to remove.
	 * @return true if the item was removed, false if it was not found.
	 */
	public boolean remove(T item) {
		int index = binarySearchFind(item);
		if (index == -1) {
			return false;
		}
		for (int i = index; i < size - 1; i++) {
			data[i] = data[i + 1];
		}
		data[size - 1] = null; // Prevent memory leak
		size--;
		return true;
	}

	/**
	 * Returns a string representation of the list.
	 *
	 * @return A string containing the elements of the list in order.
	 */
	@Override
	public String toString() {
		String result = "[ ";
		for (int i = 0; i < size; i++) {
			result += data[i] + " ";
		}
		result += "]";
		return result;
	}
}
