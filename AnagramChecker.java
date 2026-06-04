package assign04;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Assignment 4 Anagram checker class for CS2420 Summer 2026.
 * 
 * 
 * @author Jonathan Moses and Jaron Burton
 * @version 06/04/2026
 */
public class AnagramChecker {

	/**
	 * This method returns the version of the input string in which the characters
	 * are sorted lexicographically. Utilizes the insertino sort method in this
	 * class.
	 * 
	 * @param word - a String that is assumed to have no whitespace
	 * @return the string of the sorted letters in the original word
	 */
	public static String sort(String word) {
		int n = word.length();

		Character[] charWord = new Character[n];

		for (int i = 0; i < n; i++) {
			charWord[i] = word.charAt(i);
		}
		insertionSort(charWord, (char1, char2) -> char1 - char2);

		String sortedWord = "";
		// converts the array of chars into a string.
		for (int i = 0; i < n; i++) {
			sortedWord += charWord[i];
		}
		return sortedWord;

	}

	/**
	 * insertion sort implemented using a provided comparator
	 * 
	 * 
	 * @param <T>
	 * @param arrToSort - An array to be sorted
	 * @param cmp       - The comparator to be used to compare type <T>
	 */

	public static <T> void insertionSort(T[] arrToSort, Comparator<? super T> cmp) {

		for (int i = 1; i < arrToSort.length; i++) {
			T key = arrToSort[i];
			int j = i - 1;
			// loops through the sorted section of the list until it finds a value smaller
			// than the current one.
			// this indicates that the current value belongs at the index one above.
			while (j >= 0 && cmp.compare(arrToSort[j], key) > 0) {
				arrToSort[j + 1] = arrToSort[j];
				j = j - 1;
			}
			arrToSort[j + 1] = key;
		}

	}

	/**
	 * This method returns true if the two input strings are anagrams of each other,
	 * otherwise returns false. This method calls the sort(String) method.
	 * 
	 * @param word1
	 * @param word2
	 * @return true if two strings are anagrams, false otherwise.
	 */
	public static boolean areAnagrams(String word1, String word2) {
		return sort(word1.toLowerCase()).equals(sort(word2.toLowerCase()));
	}

	/**
	 * This method returns the largest group of anagrams in the input array of
	 * words, in no particular order. It returns an empty array if there are no
	 * anagrams in the input array. This method must call your areAnagrams(String,
	 * String) method.
	 * 
	 * @param wordArray - an array of Strings in no particular order
	 * @return - An array of words in the input array that constitute the largest
	 *         group of anagrams in the array
	 */
	public static String[] getLargestAnagramGroup(String[] wordArray) {
		int bestAnagramCount = 0;
		String[] bestAnagram = {};
		// Loop through each word in our array to find and count the number of anagrams.
		for (String word : wordArray) {
			int numberOfAnagrams = 0;
			ArrayList<String> anagramArr = new ArrayList<String>();
			for (int i = 0; i < wordArray.length; i++) {
				if (areAnagrams(word, wordArray[i])) {
					numberOfAnagrams++;
					anagramArr.add(wordArray[i]);
				}
			}
			// compare the current anagram set to the best anagram set so far.
			// updates the best if found to be better.
			if (numberOfAnagrams > bestAnagramCount) {
				bestAnagramCount = numberOfAnagrams;
				bestAnagram = anagramArr.toArray(new String[anagramArr.size()]);
			}
		}
		// returns an empty array if there are no anagrams. returns the array of
		// anagrams otherwise.
		if (bestAnagramCount == 1) {
			return new String[0];
		} else {
			return bestAnagram;
		}
	}

	/**
	 * This method behaves the same as the previous method, but reads the list of
	 * words from the input filename. It is assumed that the file contains one word
	 * per line. If the file does not exist or is empty, the method returns an empty
	 * array because there are no anagrams.
	 * 
	 * @param filename
	 * @return - An array of the words inside the file that constitute the largest
	 *         group of anagrams found in the file
	 */
	public static String[] getLargestAnagramGroup(String filename) {
		File file = new File(filename);
		Scanner fileScanner = null;
		// Use try catch to open the file
		try {
			fileScanner = new Scanner(file);
		} catch (FileNotFoundException e) {
			System.out.println("File not found");
			e.printStackTrace();
			// returning an empty array here avoids null pointers exceptions down below
			return new String[0];
		}
		ArrayList<String> wordList = new ArrayList<String>();
		// construct an array of words using the scanner so we can re-use the
		// getLargestAnagramGroup(String[]) method
		while (fileScanner.hasNext()) {
			wordList.add(fileScanner.nextLine());
		}
		return getLargestAnagramGroup(wordList.toArray(new String[wordList.size()]));
	}

}
