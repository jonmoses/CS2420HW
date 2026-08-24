package assign01;

/**
 * Class representing a vector of numbers of any dimension.
 *
 * @author CS 2420 staff && Jon Moses
 * @version 2026-05-13
 */
public class Vector {

	// The numbers in the vector
	private double[] data;

	// The dimension of the vector
	private int dimension;

	/**
	 * Construct a vector from an array of numbers.
	 *
	 * @implSpec Make and store a copy of the array of numbers
	 *
	 * @param numbers - an array holding the numbers for the vector
	 * @throws IllegalArgumentException if the array of numbers is empty
	 */
	public Vector(double[] numbers) {
		if (numbers.length == 0)
			throw new IllegalArgumentException("Number of entries must be positive.");
		this.dimension = numbers.length;

		// STUDENT: Add code to set the instance variable `this.data`.
		// Do not set the instance variable equal to the given parameter.
		// Instead allocate space for a new array and copy the data.
		data = new double[dimension];
		for (int index = 0; index < dimension; index++) {
			data[index] = numbers[index];
		}
	}

	/**
	 * Get the vector's dimension.
	 *
	 * @return the dimension of the vector
	 */
	public int getDimension() {
		return this.dimension;
	}

	/**
	 * Get the vector's data.
	 *
	 * @return the array of numbers in the vector
	 */
	public double[] getData() {
		return this.data;
	}

	/**
	 * Build a textual representation of a vector.
	 *
	 * @implSpec Representation consists of the numbers separated by a comma. An
	 *           example for a 4-dimensional vector: "1.0, 2.0, 3.0, 4.0"
	 */
	public String toString() {
		String returnString = "";
		for (int i = 0; i < data.length; i++) {
			returnString += data[i];
			if (i != data.length - 1) {
				returnString += ", ";
			}
		}
		return returnString;
	}

	/**
	 * Determine whether this vector is equal to another.
	 *
	 * @param obj - the other vector to check
	 * @return true if two vectors are same size with same numbers; false otherwise
	 */
	public boolean equals(Object obj) {
		if (!(obj instanceof Vector)) {
			return false;
		}
		Vector other = (Vector) obj;
		if (other.getDimension() != this.dimension) {
			return false;
		}
		for (int i = 0; i < other.dimension; i++) {
			if (other.getData()[i] != this.data[i]) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Create a new vector that is the vector sum of this and another vector.
	 *
	 * @param other - the other vector to add
	 * @return the sum of this vector and the other
	 * @throws IllegalArgumentException if two vectors have different dimensions
	 */
	public Vector add(Vector other) {
		if (other.dimension != this.dimension) {
			throw new IllegalArgumentException("Dimension mismatch");
		}
		double[] sumVector = new double[other.dimension];
		for (int i = 0; i < other.dimension; i++) {
			sumVector[i] = data[i] + other.getData()[i];
		}
		Vector returnVector = new Vector(sumVector);
		return returnVector;
	}

	/**
	 * Compute and return the dot product of this and another vector.
	 *
	 * @param other - the other vector to perform dot product with
	 * @return the dot product of this vector and the other
	 * @throws IllegalArgumentException if two vectors have different dimensions
	 */
	public double dotProduct(Vector other) {
		if (other.dimension != this.dimension) {
			throw new IllegalArgumentException("Dimension mismatch");
		}
		double sum = 0;
		for (int i = 0; i < this.dimension; i++) {
			sum += this.data[i] * other.getData()[i];
		}
		return sum;
	}
}
