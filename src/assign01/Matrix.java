package assign01;

/**
 * Class representing a matrix of numbers of any dimensions.
 *
 * @author CS 2420 staff &&  Jon Moses 
 * @version 2026-05-13
 */
public class Matrix {

	// The numbers in the matrix
	private double[][] data;

	// The number of rows in the matrix
	private int rowCount;

	// The number of columns in the matrix
	private int columnCount;

	/**
	 * Construct a matrix from a 2D-array of numbers.
	 *
	 * @implNote The 2D-array of numbers represents the rows of the matrix. - The
	 *           top left entry in the matrix is numbers[0][0] - The entry to its
	 *           right is numbers[0][1] - The entry below is numbers[1][0]
	 *
	 * @implSpec Make and store a copy of the array of numbers
	 *
	 * @param numbers - a 2D-array holding the numbers for the matrix
	 * @throws IllegalArgumentException if the array of numbers is empty or if not
	 *                                  all of the rows have the same number of
	 *                                  entries
	 */
	public Matrix(double[][] numbers) {
		if (numbers.length == 0) {
			throw new IllegalArgumentException("Number of rows must be positive");
		}
		if (numbers[0].length == 0) {
			throw new IllegalArgumentException("Number of columns must be positive");
		}
		for (int row = 1; row < numbers.length; row++) {
			if (numbers[row].length != numbers[0].length) {
				throw new IllegalArgumentException("Number of entries must be equal for all rows");
			}
		}
		this.rowCount = numbers.length;
		this.columnCount = numbers[0].length;

		// copy the data from the input matrix over to this data matrix.
		this.data = new double[numbers.length][numbers[0].length];
		for (int row = 0; row < numbers.length; row++) {
			for (int col = 0; col < numbers[0].length; col++) {
				this.data[row][col] = numbers[row][col];
			}
		}

	}

	/**
	 * Get the row count of the matrix.
	 *
	 * @return the number of rows in the matrix
	 */
	public int getRowCount() {
		return this.rowCount;
	}

	/**
	 * Get the column count of the matrix.
	 *
	 * @return the number of columns in the matrix
	 */
	public int getColumnCount() {
		return this.columnCount;
	}

	/**
	 * Build a textual representation of a matrix.
	 *
	 * @implSpec Representation consists rows separated by a newline character where
	 *           each row consists of the numbers separated by a comma. An example
	 *           for a 2x3 matrix: "1.0, 2.0, 3.0\n4.0, 5.0, 6.0".
	 */
	public String toString() {
		String returnString = "";
		for (int row = 0; row < this.data.length; row++) {
			if (row != 0) {
				returnString += "\n";
			}
			for (int col = 0; col < this.data[0].length; col++) {
				returnString += data[row][col];
				if (col != data[0].length - 1) {
					returnString += ", ";
				}
			}
		}
		return returnString;
	}

	/**
	 * Determine whether this matrix is equal to another.
	 *
	 * @param obj - the other matrix to check
	 * @return true if two matrices are same size with same numbers; false otherwise
	 */
	public boolean equals(Object obj) {
		if (!(obj instanceof Matrix)) {
			return false;
		}
		Matrix other = (Matrix) obj;
		if (other.getRowCount() != this.rowCount || other.getColumnCount() != this.columnCount) {
			return false;
		}
		for (int row = 0; row < this.rowCount; row++) {
			for (int col = 0; col < this.columnCount; col++) {
				if (this.data[row][col] != other.getRow(row).getData()[col]) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * Get a row of the matrix for a given index.
	 *
	 * @param index - the index of the row
	 * @return the matrix row as a Vector
	 * @throws IllegalArgumentException if the index is invalid
	 */
	public Vector getRow(int index) {
		if (this.data.length <= index || index < 0) {
			throw new IllegalArgumentException("index is invalid");
		}
		return new Vector(this.data[index]);
	}

	/**
	 * Get a column of the matrix for a given index.
	 *
	 * @param index - the index of the column
	 * @return the matrix column as a Vector
	 * @throws IllegalArgumentException if the index is invalid
	 */
	public Vector getColumn(int index) {
		if (this.data[0].length <= index || index < 0) {
			throw new IllegalArgumentException("index is invlaid");
		}
		double[] colData = new double[this.data.length];
		for (int row = 0; row < this.data.length; row++) {
			colData[row] = this.data[row][index];
		}
		return new Vector(colData);
	}

	/**
	 * Create a new matrix that is the matrix sum of this and another matrix.
	 *
	 * @param other - the other matrix to add
	 * @return the sum of this matrix and the other
	 * @throws IllegalArgumentException if two matrices have different dimensions
	 */
	public Matrix add(Matrix other) {
		if (this.getColumnCount() != other.getColumnCount() || this.getRowCount() != other.getRowCount()) {
			throw new IllegalArgumentException("Dimension mismatch");
		}
		double[][] sumMatrix = new double[this.getRowCount()][this.getColumnCount()];
		for (int row = 0; row < this.getRowCount(); row++) {
			for (int col = 0; col < this.getColumnCount(); col++) {
				sumMatrix[row][col] = this.data[row][col] + other.data[row][col];
			}
		}
		return new Matrix(sumMatrix);
	}

	/**
	 * Create a new matrix that is the matrix product of this and another matrix.
	 *
	 * @param other - the other matrix to multiply
	 * @return the product of this matrix and the other
	 * @throws IllegalArgumentException if the number of columns in this matrix is
	 *                                  different from the number of rows in the
	 *                                  other matrix
	 */
	public Matrix multiply(Matrix other) {
		if (this.columnCount != other.rowCount) {
			throw new IllegalArgumentException("Dimension Mismatch");
		}
		double[][] productArray = new double[this.rowCount][other.columnCount];
		for (int row = 0; row < this.rowCount; row++) {
			for (int col = 0; col < other.columnCount; col++) {
				productArray[row][col] = this.getRow(row).dotProduct(other.getColumn(col));
			}
		}
		return new Matrix(productArray);
	}

	/**
	 * Create a new vector that is the product of this matrix and a vector.
	 *
	 * @param vector - the vector to multiply
	 * @return the product of this matrix and the vector
	 * @throws IllegalArgumentException if the number of columns in this matrix is
	 *                                  different from the dimension of the vector
	 */
	public Vector multiply(Vector vector) {
		if (this.columnCount != vector.getDimension()) {
			throw new IllegalArgumentException("Size mismatch");
		}
		double[] productArray = new double[rowCount];
		for (int row = 0; row < this.rowCount; row++) {
			productArray[row] = this.getRow(row).dotProduct(vector);
		}
		return new Vector(productArray);
	}
}
