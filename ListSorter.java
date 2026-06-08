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
