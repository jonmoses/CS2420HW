package assign01;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class for Matrix class.
 *
 * @implNote The tests provided rely on a correctly implemented `equals` method.
 *           Be aware of "false positives" (tests that pass because the `equals`
 *           method incorrectly returns true)
 *
 * @author CS 2420 staff && Jon Moses (STUDENT: replace ?? with your first and
 *         last name)
 * @version 2025-08-21
 */
class MatrixTest {

	// Matrix and Vector instances to re-use in tests
	private Matrix id2x2, m2x2, m3x2, m2x5;
	private Vector v5;

	@BeforeEach
	void setup() {
		id2x2 = new Matrix(new double[][] { { 1, 0 }, { 0, 1 } });
		m2x2 = new Matrix(new double[][] { { 1.5, 5.2 }, { 6.4, 2.99 } });
		m3x2 = new Matrix(new double[][] { { 5, 4 }, { -2, 1 }, { 3, 3 } });
		m2x5 = new Matrix(new double[][] { { 1, 3, 5, 7, 9 }, { 0, 2, 4, 6, 8 } });
		v5 = new Vector(new double[] { 9, 8, 7, 6, 5 });
	}

	@Test
	void testToString() {
		assertEquals("1.0, 0.0\n0.0, 1.0", id2x2.toString());
	}

	@Test
	void testEquality() {
		assertEquals(new Matrix(new double[][] { { 5, 4 }, { -2, 1 }, { 3, 3 } }), m3x2);
	}

	@Test
	void testInequalityDifferentValues() {
		assertNotEquals(m2x2, id2x2);
	}

	@Test
	void testInequalityDifferentSizes() {
		assertNotEquals(m2x2, m3x2);
	}

	@Test
	void testGetRow1() {
		double[] expectedRowData = new double[] { -2, 1 };
		assertEquals(new Vector(expectedRowData), m3x2.getRow(1));
	}

	@Test
	void testGetColumn1() {
		double[] expectedColumnData = new double[] { 4, 1, 3 };
		assertEquals(new Vector(expectedColumnData), m3x2.getColumn(1));
	}

	@Test
	void testAdd2x2Matrices() {
		double[][] expectedData = new double[][] { { 2.5, 5.2 }, { 6.4, 3.99 } };
		assertEquals(new Matrix(expectedData), m2x2.add(id2x2));
	}

	@Test
	void testMultiplyMatrices() {
		double[][] expectedData = new double[][] {
				{ 5 * 1 + 4 * 0, 5 * 3 + 4 * 2, 5 * 5 + 4 * 4, 5 * 7 + 4 * 6, 5 * 9 + 4 * 8 },
				{ -2 * 1 + 1 * 0, -2 * 3 + 1 * 2, -2 * 5 + 1 * 4, -2 * 7 + 1 * 6, -2 * 9 + 1 * 8 },
				{ 3 * 1 + 3 * 0, 3 * 3 + 3 * 2, 3 * 5 + 3 * 4, 3 * 7 + 3 * 6, 3 * 9 + 3 * 8 }, };
		assertEquals(new Matrix(expectedData), m3x2.multiply(m2x5));
	}

	@Test
	void testMultiplyMatrixAndVector() {
		double[] expectedVectorData = new double[] { 1 * 9 + 3 * 8 + 5 * 7 + 7 * 6 + 9 * 5,
				0 * 9 + 2 * 8 + 4 * 7 + 6 * 6 + 8 * 5, };
		assertEquals(new Vector(expectedVectorData), m2x5.multiply(v5));
	}

	@Test
	void testGetRowAndColumnCount() {
		assertEquals(3, m3x2.getRowCount());
		assertEquals(2, m3x2.getColumnCount());
	}

	@Test
	void testMultiplyByIdentity() {
		assertEquals(m2x2, m2x2.multiply(id2x2));
	}

	// Tests the exception handling for each method
	@Test
	void testGetRowInvalidIndex() {
		assertThrows(IllegalArgumentException.class, () -> m3x2.getRow(5));
	}

	@Test
	void testGetColumnInvalidIndex() {
		assertThrows(IllegalArgumentException.class, () -> m3x2.getColumn(5));
	}

	@Test
	void testAddMismatchMatricesSize() {
		assertThrows(IllegalArgumentException.class, () -> m2x2.add(m3x2));
	}

	@Test
	void testMultiplyIncompatibleMatricesThrowsError() {
		assertThrows(IllegalArgumentException.class, () -> m2x5.multiply(m3x2));
	}

	@Test
	void testMultiplyMatrixAndVectorWrongSize() {
		assertThrows(IllegalArgumentException.class, () -> m3x2.multiply(v5));
	}
}
