package assign09;

import java.text.DecimalFormat;

/**
 * This class provides a simple representation for a University of Utah student.
 * Object's hashCode method is overridden with a correct hash function for this
 * object, and one that does a good job of distributing students in a hash table.
 *
 * @author Prof. Parker and Jon Moses
 * @version July 2026
 */
public class StudentGoodHash {

	private int uid;
	private String firstName;
	private String lastName;

	/**
	 * Creates a new student with the specified uid, firstName, and lastName.
	 *
	 * @param uid
	 * @param firstName
	 * @param lastName
	 */
	public StudentGoodHash(int uid, String firstName, String lastName) {
		this.uid = uid;
		this.firstName = firstName;
		this.lastName = lastName;
	}

	/**
	 * Getter for this Student's UID.
	 *
	 * @return the UID for this object
	 */
	public int getUid() {
		return this.uid;
	}

	/**
	 * Getter for this Student's first name.
	 *
	 * @return the first name for this object
	 */

	public String getFirstName() {
		return this.firstName;
	}

	/**
	 * Getter for this Student's last name.
	 *
	 * @return the last name for this object
	 */
	public String getLastName() {
		return this.lastName;
	}

	/**
	 * Determines whether the given object is the same as this Student.
	 *
	 * @return true if both objects have the same UID, first name, and last name; false otherwise
	 */
	public boolean equals(Object other) {
		if(!(other instanceof StudentGoodHash))
			return false;

		StudentGoodHash rhs = (StudentGoodHash) other;

		return this.uid == rhs.uid && this.firstName.equals(rhs.firstName) && this.lastName.equals(rhs.lastName);
	}

	/**
	 * Generates a textual representation of this Student.
	 *
	 * @return a textual representation of this object
	 */
	public String toString() {
		DecimalFormat formatter = new DecimalFormat("0000000");
		return firstName + " " + lastName + " (u" + formatter.format(uid) + ")";
	}

	/**
	 * Returns a hash code for this Student.
	 *
	 * @return a hash code for this object
	 */
	public int hashCode() {
		int sum = 1;
		for (char character : firstName.toCharArray()) {
			sum += character;
			sum *= 31;
		}
		for (char character : lastName.toCharArray()) {
			sum += character;
			sum *= 31;
		}
		sum *= uid;
		return sum;
		
	}
}
