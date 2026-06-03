package assign04;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
		String[] testAnagrams = {"haha", "Reacts", "Crates", "Deco"};
		String[] answer = {"Reacts", "Crates"};
		assertTrue(Arrays.equals(answer,AnagramChecker.getLargestAnagramGroup(testAnagrams)));
	}
	
	
	@Test
	//src/assign02/a_small_2420_class.txt
	void testReturnLargestGroupFromFile() {
		System.out.println(Arrays.toString(AnagramChecker.getLargestAnagramGroup("src/assign04/sample_word_list.txt")));
	}
}
