package assign05;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ListSorterTest {
	private ArrayList<Integer> intList;
	private ArrayList<Integer> sortedList;

	@BeforeEach
	void setUp() throws Exception {
		intList = new ArrayList<Integer>();
		sortedList = new ArrayList<Integer>();

		for (int i = 9; i >= 0; i--) {
			intList.add(i);
		}
		for (int i = 0; i < 10; i++) {
			sortedList.add(i);
		}
	}

	@Test
	void testMergeSort() {
		ListSorter.mergesort(intList, 1);
		assertEquals(sortedList, intList);

	}

}
