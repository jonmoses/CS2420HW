package assign03;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * This class contains tests for ArraySet.
 * 
 * @author Jaron Burton & Jon Moses
 * @version 2026-05-27
 */
class ArraySetTest {
	private ArraySet<Integer> testArray;
	private IntegerComparator intCompare;
	private ArraySet<Integer> testComparatorArray;
	private ArraySet<Integer> randomArray;
	private ArraySet<Integer> massiveArray;
	private ArraySet<Integer> largerArray;
	private ArraySet<Integer> nullArraySet;

	@BeforeEach
	void setUp() throws Exception {
		testArray = new ArraySet<Integer>();
		intCompare = new IntegerComparator();
		testComparatorArray = new ArraySet<Integer>(intCompare);
		randomArray = new ArraySet<Integer>();
		massiveArray = new ArraySet<Integer>();
		largerArray = new ArraySet<Integer>();
		nullArraySet = new ArraySet<Integer>();

		for (int i = 0; i < 10; i++) {
			testArray.add(i);
			testComparatorArray.add(i);
			randomArray.add((int) (Math.random() * 10));
		}
		for (int i = 0; i < 10; i++) {

		}

		for (int i = 0; i < 10000; i++) {
			massiveArray.add(i);
		}

	}

	@Test
	void testContains() {
		assertTrue(testArray.contains(5));
	}

	@Test
	void testNullArray() {
		ArraySet<Integer> nullArraySet = new ArraySet<Integer>();
		assertFalse(nullArraySet.contains(5));
	}

	@Test
	void testRemove() {
		assertEquals(9, testArray.remove(9));
	}

	@Test
	void testRemoveMassive() {
		assertEquals(9999, massiveArray.remove(9999));
	}

	@Test
	void testRandomArraySorted() {
		System.out.println(Arrays.toString(randomArray.toArray()));
	}

	@Test
	void testArrays() {
		System.out.println(Arrays.toString(testArray.toArray()));
	}

	@Test
	void testContainsAllNull() {
		ArrayList<Integer> smallArr = new ArrayList<Integer>();

		for (int i = 0; i < 5; i++) {
			smallArr.add(i);
		}
		assertEquals(false, nullArraySet.containsAll(smallArr));
	}

	@Test
	void testContainsAllMassiveArray() {
		ArrayList<Integer> smallArr = new ArrayList<Integer>();

		for (int i = 0; i < 5; i++) {
			smallArr.add(i);
		}
		assertTrue(massiveArray.containsAll(smallArr));
	}

	@Test
	void testContainsLargeMissingItem() {
		assertFalse(testArray.contains(100));
	}

	@Test
	void testContainsSmallMissingItem() {
		assertFalse(testArray.contains(-1));
	}

	@Test
	void testRemoveMiddleElement() {
		testArray.remove(5);

		assertFalse(testArray.contains(5));
		assertEquals(9, testArray.size());
	}

	@Test
	void testRemoveFirstElement() {
		testArray.remove(0);

		assertFalse(testArray.contains(0));
		assertEquals(9, testArray.size());
	}

	@Test
	void testRemoveMissingElement() {
		assertNull(testArray.remove(100));
	}

	@Test
	void testNoDuplicates() {
		testArray.add(5);

		assertEquals(10, testArray.size());
	}

	@Test
	void testClear() {
		testArray.clear();

		assertEquals(0, testArray.size());
		assertTrue(testArray.isEmpty());
	}

}
