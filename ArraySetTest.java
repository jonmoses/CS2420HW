package assign03;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArraySetTest {
	private ArraySet<Integer> testArray;
	private IntegerComparator intCompare;
	private ArraySet<Integer> testComparatorArray;

	@BeforeEach
	void setUp() throws Exception {
		testArray = new ArraySet<Integer>();
		intCompare = new IntegerComparator();
		testComparatorArray = new ArraySet<Integer>(intCompare);
		for (int i = 0; i < 10; i++) {
			testArray.add(i);
			testComparatorArray.add(i);
		}
	}

	@Test
	void testContains() {

		assertTrue(testArray.contains(5));
	}

	@Test
	void testArrays() {
		System.out.println(Arrays.toString(testArray.toArray()));

	}

}
