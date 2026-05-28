package assign03;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArraySetTest {
	private ArraySet<Integer> testArray;
	private IntegerComparator intCompare;
	private ArraySet<Integer> testComparatorArray;
	private ArraySet<Integer> randomArray;
	private ArraySet<Integer> massiveArray;
	private ArraySet<Integer> largerArray; 
	

	@BeforeEach
	void setUp() throws Exception {
		testArray = new ArraySet<Integer>();
		intCompare = new IntegerComparator();
		testComparatorArray = new ArraySet<Integer>(intCompare);
		randomArray = new ArraySet<Integer>();
		massiveArray = new ArraySet<Integer>();
		largerArray = new ArraySet<Integer>();
		
		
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
	
	
	
	

}
