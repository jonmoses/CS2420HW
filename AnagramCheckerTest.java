package assign04;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Assignment 4 Anagram checker test cases for CS2420 Summer 2026
 * 
 * @author Jonathan Moses and Jaron Burton
 * @version 06/04/2026
 */
class AnagramCheckerTest {
	private Integer[] testIntegers;

	@BeforeEach
	void setUp() throws Exception {

		testIntegers = new Integer[6];
		for (int i = 0; i < 6; i++) {
			testIntegers[5 - i] = i;
		}
	}

	@Test
	void testInsertionSort() {
		Integer[] correctArr = { 0, 1, 2, 3, 4, 5 };
		AnagramChecker.insertionSort(testIntegers, (int1, int2) -> int1.compareTo(int2));
		assertEquals(Arrays.toString(correctArr), Arrays.toString(testIntegers));
	}

	@Test
	void testAreAnagrams() {
		assertTrue(AnagramChecker.areAnagrams("Crates", "Reacts"));
	}

	@Test
	void testReturnLargestGroup() {
		String[] testAnagrams = { "haha", "Reacts", "Crates", "Deco" };
		String[] answer = { "Reacts", "Crates" };
		assertTrue(Arrays.equals(answer, AnagramChecker.getLargestAnagramGroup(testAnagrams)));
	}

	@Test
	// src/assign02/a_small_2420_class.txt
	void testReturnLargestGroupFromFile() {
		System.out.println(Arrays.toString(AnagramChecker.getLargestAnagramGroup("src/assign04/sample_word_list.txt")));
	}

	@Test
	void testInsertionSortAlreadySorted() {
		Integer[] sorted = { 0, 1, 2, 3, 4, 5 };
		Integer[] expected = { 0, 1, 2, 3, 4, 5 };
		AnagramChecker.insertionSort(sorted, (a, b) -> a.compareTo(b));
		assertEquals(Arrays.toString(expected), Arrays.toString(sorted));
	}

	@Test
	void testInsertionSortSingleElement() {
		Integer[] single = { 42 };
		AnagramChecker.insertionSort(single, (a, b) -> a.compareTo(b));
		assertEquals("[42]", Arrays.toString(single));
	}

	@Test
	void testSort() {
		assertEquals("ehllo", AnagramChecker.sort("hello"));
	}

	@Test
	void testAreAnagramsFalse() {
		assertFalse(AnagramChecker.areAnagrams("hello", "World"));
	}

	@Test
	void testGetLargestAnagramGroupNoAnagrams() {
		String[] noAnagrams = { "apple", "banana", "cherry" };
		assertEquals(0, AnagramChecker.getLargestAnagramGroup(noAnagrams).length);
	}

	@Test
	void testAreAnagramsDifferentLengths() {
		assertFalse(AnagramChecker.areAnagrams("cat", "cats"));
	}

	@Test
	void testGetLargestAnagramGroupThreePlus() {
		String[] words = { "eat", "tea", "tan", "ate", "nat", "bat" };
		String[] expected = { "eat", "tea", "ate" };
		assertEquals(3, AnagramChecker.getLargestAnagramGroup(words).length);
		assertTrue(Arrays.equals(expected, AnagramChecker.getLargestAnagramGroup(words)));
	}
}
