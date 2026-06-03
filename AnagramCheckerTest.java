package assign04;

import static org.junit.jupiter.api.Assertions.*;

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
		Integer[] correctArr = {0, 1, 2, 3, 4, 5};
		AnagramChecker.insertionSort(testIntegers, (int1, int2) -> int1 - int2);
		assertEquals(correctArr, testIntegers);
	}

}
