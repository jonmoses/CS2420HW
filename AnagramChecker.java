package assign04;

import java.util.Comparator;

public class AnagramChecker {

	/**
	 * This method returns the version of the input string in which the characters
	 * are sorted lexicographically. The sorting must be accomplished using your
	 * implementation of insertion sort described next.
	 * 
	 * @param word
	 * @return
	 */
	public static String sort(String word) {
		return word;

	}

	/**
	 * This generic method sorts the input array using an insertion sort and the
	 * input Comparator object.
	 * 
	 * 
	 * @param <T>
	 * @param arr
	 * @param cmp
	 */
	public static <T> void insertionSort(T[] arr, Comparator<? super T> cmp) {
		
		for (int i = 1; i < arr.length; i++) {
			for (int j = arr.length - i - 1; j > 0; j--) {
				if (cmp.compare(arr[i], arr[j]) > 0) {
					T swap = null;
					arr[j + 1] = swap;
					arr[j + 1] = arr[i];
					arr[i] = swap;
				}
			}
		}
	}

	/**
	 * This method returns true if the two input strings are anagrams of each other,
	 * otherwise returns false. This method must call your sort(String) method.
	 * 
	 * @param word1
	 * @param word2
	 * @return
	 */
	public static boolean areAnagrams(String word1, String word2) {
		return false;

	}

	/**
	 * This method returns the largest group of anagrams in the input array of
	 * words, in no particular order. If m is the size of the largest anagram group,
	 * for automated testing we assume that there is only one anagram group of size
	 * m. It returns an empty array if there are no anagrams in the input array.
	 * This method must call your areAnagrams(String, String) method.
	 * 
	 * @param arr
	 * @return
	 */
	public static String[] getLargestAnagramGroup(String[] arr) {
		return arr;

	}

	/**
	 * This method behaves the same as the previous method, but reads the list of
	 * words from the input filename. It is assumed that the file contains one word
	 * per line. If the file does not exist or is empty, the method returns an empty
	 * array because there are no anagrams. This method must call your
	 * getLargestAnagramGroup(String[]) method.
	 * 
	 * @param filename
	 * @return
	 */
	public static String[] getLargestAnagramGroup(String filename) {
		return null;

	}

}
