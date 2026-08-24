package assign01;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for Vector class.
 *
 * @implNote The tests provided rely on a correctly implemented `equals` method.
 *           Be aware of "false positives" (tests that pass because the `equals`
 *           method incorrectly returns true)
 *
 * @author CS 2420 staff && Jon Moses
 * @version 2026-05-13
 */
public class VectorTest {

	// Vector instances to re-use in tests
	private Vector u3, v3, u5, v5;

	@BeforeEach
	void setup() {
		u3 = new Vector(new double[] { 2, 5, -1 });
		v3 = new Vector(new double[] { 3.1, 3.14, 3.141 });
		u5 = new Vector(new double[] { 1, 2, 3, 4, 5 });
		v5 = new Vector(new double[] { 9, 8, 7, 6, 5 });
	}

	@Test
	void testToString() {
		assertEquals("2.0, 5.0, -1.0", u3.toString());
	}

	@Test
	void testEquality() {
		assertEquals(new Vector(new double[] { 2, 5, -1 }), u3);
	}

	@Test
	void testInequalityDifferentValues() {
		assertNotEquals(u3, v3);
	}

	@Test
	void testInequalityDifferentDimensions() {
		assertNotEquals(u3, u5);
	}

	@Test
	void testAdd() {
		double[] expectedData = new double[] { 5.1, 8.14, 2.141 };
		assertEquals(new Vector(expectedData), u3.add(v3));
	}

	@Test
	void testAddIncompatibleVectors() {
		assertThrows(IllegalArgumentException.class, () -> u3.add(u5));
	}

	@Test
	void testDotProduct() {
		double expectedValue = 1 * 9 + 2 * 8 + 3 * 7 + 4 * 6 + 5 * 5;
		assertEquals(expectedValue, u5.dotProduct(v5));
	}

	@Test
	void testAddIsCommutative() {
		assertEquals(u3.add(v3), v3.add(u3));
	}

	@Test
	void testDotProductWithZeroVector() {
		Vector zero = new Vector(new double[] { 0, 0, 0 });
		assertEquals(0.0, u3.dotProduct(zero));
	}

	@Test
	void testGetDimension() {
		assertEquals(3, u3.getDimension());
		assertEquals(5, u5.getDimension());
	}

	// Exception handling
	@Test
	void testConstructorEmptyArrayError() {
		assertThrows(IllegalArgumentException.class, () -> new Vector(new double[] {}));
	}

	@Test
	void testDotProductWrongSize() {
		assertThrows(IllegalArgumentException.class, () -> u3.dotProduct(u5));
	}

}
