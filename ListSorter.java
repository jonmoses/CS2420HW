package assign05;

import java.util.List;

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
	 * @param <T>
	 * @param list
	 * @param threshold
	 */
	public static <T extends Comparable<? super T>> void mergesort(List<T> list, int threshold) {
		if (threshold < 0) {
			throw new IllegalArgumentException("invalid threshold");
		}
		if (list.size() <= 1) {
			return;
		}

		mergesortHelper(list, threshold);

	}

	private static <T extends Comparable<? super T>> void mergesortHelper(List<T> list, int threshold) {
		if (list.size() <= threshold) {
			insertionsort(list);
			return;
		}

		int middleIndex = list.size() / 2;
		List<T> lowArr = list.subList(0, middleIndex - 1);
		List<T> highArr = list.subList(middleIndex, list.size());

		mergesortHelper(lowArr, threshold);
		mergesortHelper(highArr, threshold);

		int lowArrIndex = 0;
		int highArrIndex = 0;
		int originalArrIndex = 0;
		while (lowArrIndex < lowArr.size() && highArrIndex < highArr.size()) {
			if (lowArr.get(lowArrIndex).compareTo(highArr.get(highArrIndex)) <= 0) {
				list.set(originalArrIndex, lowArr.get(lowArrIndex));
			} else {
				list.set(originalArrIndex, highArr.get(highArrIndex));
			}
		}

	}

	private static <T extends Comparable<? super T>> void insertionsort(List<T> list) {
		int size = list.size();

		for (int unsortedStart = 0; unsortedStart < size; unsortedStart++) {
			T unsortedValue = list.get(unsortedStart);
			for (int j = unsortedStart - 1; j >= 0; j++) {
				if (unsortedValue.compareTo(list.get(j)) > 0) {
					list.set(unsortedStart, list.get(j));
					list.set(j, unsortedValue);
				}
			}

		}

//		int n = list.size();
//
//		for (int i = 1; i < n; i++) {
//			T key = list.get(i);
//			int j = i - 1;
//
//			while (j >= 0 && list.get(j).compareTo(key) > 0) {
//				list.set(j + 1, key);
//				j = j - 1;
//			}
//
//			list.set(j + 2, key);
//		}
	}

	/**
	 * This method performs a quicksort on the generic List given as input. The
	 * second parameter indicates the method for selecting a pivot element. (During
	 * analysis, you will perform timing experiments to determine which
	 * pivot-choosing strategy works best.) An instance of any class that implements
	 * the provided PivotChooser interface may be used.
	 * 
	 * This should be a "driver" method, which calls your private recursive
	 * quicksort method. Unlike for merge sort, your quicksort implementation must
	 * not switch over to insertion sort at any point.
	 * 
	 * @param <T>
	 * @param list
	 * @param chooser
	 */
	public static <T extends Comparable<? super T>> void quicksort(List<T> list, PivotChooser<T> chooser) {

	}

	/**
	 * This method generates and returns a List of integers 1 to size in ascending
	 * order. For the analysis, make sure this returns an ArrayList instance of the
	 * List interface.
	 * 
	 * @param size
	 * @return
	 */
	public static List<Integer> generateAscending(int size) {
		return null;

	}

	/**
	 * This method generates and returns a List of integers 1 to size in permuted
	 * order (i,e., randomly ordered). You may adapt the shuffle method written in
	 * Class Meeting 8 or make use of Java's Collections.shuffle method. Again, make
	 * sure to return an ArrayList for the analysis
	 * 
	 * @param size
	 * @return
	 */
	public static List<Integer> generatePermuted(int size) {
		return null;

	}

	/**
	 * This method generates and returns an List of integers 1 to size in descending
	 * order. Again, make sure to return an ArrayList for the analysis.
	 * 
	 * 
	 * @param size
	 * @return
	 */
	public static List<Integer> generateDescending(int size) {
		return null;

	}

}
