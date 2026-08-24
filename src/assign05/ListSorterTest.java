package assign05;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ListSorterTest {
	private ArrayList<Integer> sortedAscendingList;
	private ArrayList<Integer> sortedAscendingListOdd;
	private ArrayList<Integer> randomOrderListOdd;
	private ArrayList<Integer> randomOrderList;
	private ArrayList<Integer> reverseOrderList;
	private ArrayList<Integer> largeUnsortedList;
	private ArrayList<Integer> largeSortedList;

	@BeforeEach
	void setUp() throws Exception {
		sortedAscendingList = (ArrayList<Integer>) ListSorter.generateAscending(10);
		randomOrderList = (ArrayList<Integer>) ListSorter.generatePermuted(10);
		reverseOrderList = (ArrayList<Integer>) ListSorter.generateDescending(10);
		largeUnsortedList = (ArrayList<Integer>) ListSorter.generatePermuted(100);
		largeSortedList = (ArrayList<Integer>) ListSorter.generateAscending(100);
		sortedAscendingListOdd = (ArrayList<Integer>) ListSorter.generateAscending(9);
		randomOrderListOdd = (ArrayList<Integer>) ListSorter.generatePermuted(9);

	}

	@Test
	void testMergeSortRandomList() {
		ListSorter.mergesort(randomOrderList, 1);
		assertEquals(sortedAscendingList, randomOrderList);

	}

	@Test
	void testMergeSortReversedList() {
		ListSorter.mergesort(reverseOrderList, 1);
		assertEquals(sortedAscendingList, reverseOrderList);

	}

	@Test
	void testAlreadySortedList() {
		ArrayList<Integer> sortedList = (ArrayList<Integer>) ListSorter.generateAscending(10);
		ListSorter.mergesort(sortedAscendingList, 1);
		assertEquals(sortedList, sortedAscendingList);

	}

	@Test
	void testMergesortLargeList() {
		ListSorter.mergesort(largeUnsortedList, 1);
		assertEquals(largeSortedList, largeUnsortedList);

	}

	@Test
	void testQuickSortRandomList() {

		ListSorter.quicksort(randomOrderListOdd, new FirstPivotChooser<Integer>());
		assertEquals(sortedAscendingListOdd, randomOrderListOdd);

	}

	@Test
	void testQuickSortRandomListMedian() {

		ListSorter.quicksort(randomOrderListOdd, new MedianOfThreePivotChooser<Integer>());
		assertEquals(sortedAscendingListOdd, randomOrderListOdd);

	}

	@Test
	void testQuickSortRandomListRandom() {

		ListSorter.quicksort(randomOrderListOdd, new RandomPivotChooser<Integer>());
		assertEquals(sortedAscendingListOdd, randomOrderListOdd);

	}

}
