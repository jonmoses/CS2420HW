package assign02;

import org.hamcrest.core.IsInstanceOf;

/**
 * This class represents a University of Utah student, in which the uNID cannot
 * change once the student is created.  Note that each student's uNID is unique.
 * 
 * @author CS 2420 course staff and ??
 * @version 2025-05-15
 */
public class UofUStudent {

	private String firstName;
	private String lastName;
	private int uNID;
	
	/**
	 * Creates a student from the given first name, last name, and uNID.
	 *
	 * @param firstName - the student's first name
	 * @param lastName - the student's last name
	 * @param uNID - the student's unique University of Utah ID (immutable once set)
	 */
	public UofUStudent(String firstName, String lastName, int uNID) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.uNID = uNID;
	}

	/**
	 * Getter method for the first name field of this student object.
	 * 
	 * @return this student's first name
	 */
	public String getFirstName() {
		return this.firstName;
	}


	/**
	 * Getter method for the last name field of this student object.
	 * 
	 * @return this student's last name
	 */
	public String getLastName() {
		return this.lastName;
	}


	/**
	 * Getter method for the uNID field of this student object.
	 * 
	 * @return this student's uNID
	 */
	public int getUNID() {
		return this.uNID;
	}
	
	/**
	 * Setter method for the name fields of this student object.
	 * 
	 * NOTE: This method is provided since a student's name(s) may change.
	 *       No setter method is provided for the uNID, since it may not change.
	 * 
	 * @param firstName - updated first name
	 * @param lastName - updated last name
	 */
	public void updateName(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}
	
	/**
	 * Two University of Utah students are considered equal if they have the same uNID.
	 * 
	 * @param other - the object being compared with this student
	 * @return true if the other object is a UofUStudent type and is equal to this student, 
	 *         false otherwise
	 */
	public boolean equals(Object other) {		
		if (!(other instanceof UofUStudent)) {
			return false;
		}
		UofUStudent otherStudent = (UofUStudent) other;
		return this.uNID == otherStudent.uNID;
	}

	/**
	 * Returns a textual representation of this student.
	 */
	public String toString() {
		return (
			this.firstName + " " + this.lastName +
			" (u" + String.format("%07d", this.uNID) + ")"
		);
	}

}