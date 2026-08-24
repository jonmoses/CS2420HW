package assign05;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.hamcrest.core.IsNull;

public class ListSorter {

	/**
	 * This method performs a merge sort on the generic List given as input. If the
	 * threshold value provided is not positive, throw an IllegalArgumentException.
	 * 
	 * This should be a "driver" method, which calls your private recursive merge
	 * sort method.
	 * 
	 * Your implementation must switch over to insertion sort when the size of the
	 * sublist to be sorted is less than or equal to the threshold parameter. You
	 * will perform timing experiments to determine which threshold value works
	 * best.
	 * 
	 * @param <T>       The type of elements in the list, which must be comparable
	 * @param list      The target list to sort
	 * @param threshold The sublist size boundary below which insertion sort is used
	 */
	public static <T extends Comparable<? super T>> void mergesort(List<T> list, int threshold) {
		if (threshold <= 0) {
			throw new IllegalArgumentException("Threshold must be a positive integer.");
		}

		if (list == null || list.size() <= 1) {
			return;
		}

		mergesortHelper(list, 0, list.size() - 1, threshold);
	}

	/**
	 * 
	 */
	private static <T extends Comparable<? super T>> void mergesortHelper(List<T> list, int startIndex, int endIndex,
			int threshold) {
		if (startIndex >= endIndex) {
			return;
		}

		int currentSublistSize = endIndex - startIndex + 1;

		if (currentSublistSize <= threshold) {
			InsertionSort(list, startIndex, endIndex);
			return;
		}

		int midpointIndex = startIndex + (endIndex - startIndex) / 2;

		mergesortHelper(list, startIndex, midpointIndex, threshold);
		mergesortHelper(list, midpointIndex + 1, endIndex, threshold);

		merge(list, startIndex, midpointIndex, endIndex);
	}

	/**
	 * 
	 * 
	 */
	private static <T extends Comparable<? super T>> void merge(List<T> list, int startIndex, int midpointIndex,
			int endIndex) {
		List<T> leftSegment = new ArrayList<>(list.subList(startIndex, midpointIndex + 1));
		List<T> rightSegment = new ArrayList<>(list.subList(midpointIndex + 1, endIndex + 1));

		int leftPointer = 0;
		int rightPointer = 0;
		int mainListPointer = startIndex;

		while (leftPointer < leftSegment.size() && rightPointer < rightSegment.size()) {
			if (leftSegment.get(leftPointer).compareTo(rightSegment.get(rightPointer)) <= 0) {
				list.set(mainListPointer, leftSegment.get(leftPointer));
				leftPointer++;
			} else {
				list.set(mainListPointer, rightSegment.get(rightPointer));
				rightPointer++;
			}
			mainListPointer++;
		}

		while (leftPointer < leftSegment.size()) {
			list.set(mainListPointer, leftSegment.get(leftPointer));
			leftPointer++;
			mainListPointer++;
		}

		while (rightPointer < rightSegment.size()) {
			list.set(mainListPointer, rightSegment.get(rightPointer));
			rightPointer++;
			mainListPointer++;
		}
	}

	/**
	 * 
	 */
	private static <T extends Comparable<? super T>> void InsertionSort(List<T> list, int startIndex, int endIndex) {
		for (int currentElementIndex = startIndex + 1; currentElementIndex <= endIndex; currentElementIndex++) {
			T currentKey = list.get(currentElementIndex);
			int comparisonIndex = currentElementIndex - 1;

			while (comparisonIndex >= startIndex && list.get(comparisonIndex).compareTo(currentKey) > 0) {
				list.set(comparisonIndex + 1, list.get(comparisonIndex));
				comparisonIndex--;
			}
			list.set(comparisonIndex + 1, currentKey);
		}
	}

	/**
	 * This method performs a quicksort on the generic List given as input. The
	 * second parameter indicates the method for selecting a pivot element.
	 * 
	 * This should be a "driver" method, which calls your private recursive
	 * quicksort method. Unlike for merge sort, your quicksort implementation must
	 * not switch over to insertion sort at any point.
	 */
	public static <T extends Comparable<? super T>> void quicksort(List<T> list, PivotChooser<T> chooser) {
		if (list.size() <= 1 || list == null) {
			return;
		}
		quicksortHelper(list, 0, list.size() - 1, chooser);

	}

	/**
	 * Recursive helper method for the quicksort algorithm.
	 */
	private static <T extends Comparable<? super T>> void quicksortHelper(List<T> list, int startIndex, int endIndex,
			PivotChooser<T> chooser) {

		if (list.size() <= 1 || startIndex >= endIndex) {
			return;
		}

		int pivotIndex = chooser.getPivotIndex(list, startIndex, endIndex);

		// swap pivot to last index and swap previous last value to former pivot index

		T temp = list.get(endIndex);
		list.set(endIndex, list.get(pivotIndex));
		list.set(pivotIndex, temp);

		T pivotValue = list.get(endIndex);

		int bottomSearchIndex = startIndex;
		int topSearchIndex = endIndex - 1;
		boolean bottomFound = false;
		boolean topFound = false;

		while (bottomSearchIndex <= topSearchIndex) {

			if (!(list.get(bottomSearchIndex).compareTo(pivotValue) > 0)) {
				bottomSearchIndex++;
			} else {
				bottomFound = true;
			}
			// checks if the current value at top search index is less than the pivot, if
			// its not, we increment the top search index
			// if it is, we set the found == to true
			if (!(list.get(topSearchIndex).compareTo(pivotValue) < 0)) {
				topSearchIndex--;
			} else {
				topFound = true;
			}

			// once a value for the top and bottom have been found, swap their indexes
			if (bottomFound && topFound) {
				T swap = list.get(bottomSearchIndex);
				list.set(bottomSearchIndex, list.get(topSearchIndex));
				list.set(topSearchIndex, swap);
				bottomFound = false;
				topFound = false;
			}
		}

		// swapping the pivot back into place
		list.set(endIndex, list.get(bottomSearchIndex));
		list.set(bottomSearchIndex, pivotValue);

		// recursive call
		if (!(startIndex == bottomSearchIndex)) {
			quicksortHelper(list, startIndex, bottomSearchIndex - 1, chooser);
		}

		if (!(endIndex == topSearchIndex)) {
			quicksortHelper(list, bottomSearchIndex + 1, endIndex, chooser);
		}

	}

	/**
	 * This method generates and returns a List of integers 1 to size in ascending
	 * order. For the analysis, make sure this returns an ArrayList instance of the
	 * List interface.
	 */
	public static List<Integer> generateAscending(int size) {
		List<Integer> ascendingList = new ArrayList<>(size);
		for (int value = 1; value <= size; value++) {
			ascendingList.add(value);
		}
		return ascendingList;
	}

	/**
	 * This method generates and returns a List of integers 1 to size in permuted
	 * order (i.e., randomly ordered).
	 */
	public static List<Integer> generatePermuted(int size) {
		List<Integer> randomList = generateAscending(size);
		Collections.shuffle(randomList);
		return randomList;
	}

	/**
	 * This method generates and returns a List of integers 1 to size in descending
	 * order. Again, make sure to return an ArrayList for the analysis.
	 */
	public static List<Integer> generateDescending(int size) {
		List<Integer> descendingList = new ArrayList<>(size);
		for (int value = size; value >= 1; value--) {
			descendingList.add(value);
		}
		return descendingList;
	}
}
