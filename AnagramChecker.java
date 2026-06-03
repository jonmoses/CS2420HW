package assign04;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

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
		int n = word.length();

		Character[] charWord = new Character[n];

		for (int i = 0; i < n; i++) {
			charWord[i] = word.charAt(i);
		}
		insertionSort(charWord, (char1, char2) -> char1 - char2);

		String sortedWord = "";

		for (int i = 0; i < n; i++) {
			sortedWord += charWord[i];
		}
		return sortedWord;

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
		int n = arr.length;

		for (int i = 1; i < n; i++) {
			T key = arr[i];
			int j = i - 1;

			while (j >= 0 && cmp.compare(arr[j], key) > 0) {
				arr[j + 1] = arr[j];
				j = j - 1;
			}

			arr[j + 1] = key;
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
		return sort(word1.toLowerCase()).equals(sort(word2.toLowerCase()));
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
		int bestAnagramCount = 0;
		String[] bestAnagram = {};
		for (String word : arr) {
			int numberOfAnagrams = 0;
			ArrayList<String> anagramArr = new ArrayList<String>();
			for (int i = 0; i < arr.length; i++) {
				if (areAnagrams(word, arr[i])) {
					numberOfAnagrams++;
					anagramArr.add(arr[i]);
				}
			}
			if (numberOfAnagrams > bestAnagramCount) {
				bestAnagramCount = numberOfAnagrams;
				bestAnagram = anagramArr.toArray(new String[anagramArr.size()]);
			}
		}
		return bestAnagram;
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
		File file = new File(filename);
		Scanner fileScanner = null;
		try {
			fileScanner = new Scanner(file);
		} catch (FileNotFoundException e) {
			System.out.println("File not found");
			e.printStackTrace();
		}
		ArrayList<String> wordList = new ArrayList<String>();
		while (fileScanner.hasNext()) {
			wordList.add(fileScanner.nextLine());
		}
		return getLargestAnagramGroup(wordList.toArray(new String[wordList.size()]));
	}

}
