package assign02;

import java.util.ArrayList;

/**
 * Represents a CS 2420 student whose contact information type is generic,
 * allowing the same logic to work with email addresses, mailing addresses,
 * phone numbers, or any other contact type. Holds four categories of scores
 * (exams, quizzes, assignments, labs) used to compute final scores and grades.
 *
 * @param <Type> the type used to store this student's contact information
 *
 * @author CS 2420 course staff and Jonathan Moses, Jaron Burton
 * @version 2026-05-18
 */
public class CS2420StudentGeneric<Type> extends UofUStudent {

	private String firstName;
	private String lastName;
	private int uNID;
	private Type contactInfo;
	private ArrayList<Double> exams = new ArrayList<Double>();
	private ArrayList<Double> quizzes = new ArrayList<Double>();
	private ArrayList<Double> assignments = new ArrayList<Double>();
	private ArrayList<Double> labs = new ArrayList<Double>();

	/**
	 * The four score categories a CS 2420 student can receive grades in.
	 */
	protected enum AssignmentCategory {
		EXAM, QUIZ, ASSIGNMENT, LAB
	}

	/**
	 * Creates a CS 2420 student with the given name, uNID, and contact info.
	 *
	 * @param firstName - the student's first name
	 * @param lastName - the student's last name
	 * @param uNID - the student's unique University of Utah ID
	 * @param contactInfo - the student's contact information
	 */
	public CS2420StudentGeneric(String firstName, String lastName, int uNID, Type contactInfo) {
		super(firstName, lastName, uNID);
		this.contactInfo = contactInfo;

	}

	/**
	 * Records a single score for this student in the given category.
	 *
	 * If the category is not one of "exam", "quiz", "assignment", or "lab"
	 * this method has no effect.
	 *
	 * @param score - the numeric score to record
	 * @param category - one of "exam", "quiz", "assignment", or "lab"
	 */
	public void addScore(double score, String category) {
		// checks if its a valid category and breaks out of the function if not.
		if (!category.equals("exam") && !category.equals("quiz") && !category.equals("assignment")
				&& !category.equals("lab")) {
			return;
		}

		// convert to our enumerated assignment category to allow a switch statement to
		// be used easily
		AssignmentCategory type = AssignmentCategory.valueOf(category.toUpperCase());

		switch (type) {
		case EXAM:
			exams.add(score);
			break;
		case QUIZ:
			quizzes.add(score);
			break;
		case ASSIGNMENT:
			assignments.add(score);
			break;
		case LAB:
			labs.add(score);
			break;
		default:
			;
		}

	}

	/**
	 * Computes this student's final score as a weighted average:
	 * 55% exams, 30% assignments, 7.5% labs, and 7.5% quizzes. Each category's
	 * contribution is the simple average of all scores recorded in that category.
	 *
	 * @return the weighted final score, or 0 if the student is missing scores in
	 *         any of the four categoriesd
	 */
	public double computeFinalScore() {
		double avgExam = 0;
		double avgQuiz = 0;
		double avgAssignment = 0;
		double avgLabs = 0;

		// checks if any categories are empty and returns 0 if so
		if (exams.size() == 0 || quizzes.size() == 0 || assignments.size() == 0 || labs.size() == 0) {
			return 0.0;

		}

		double finalScore;

		// sums each category
		for (int i = 0; i < exams.size(); i++) {
			avgExam += exams.get(i);
		}
		for (int i = 0; i < quizzes.size(); i++) {
			avgQuiz += quizzes.get(i);
		}
		for (int i = 0; i < assignments.size(); i++) {
			avgAssignment += assignments.get(i);
		}
		for (int i = 0; i < labs.size(); i++) {
			avgLabs += labs.get(i);
		}

		// divide the sum total by the size to get an average percent
		avgExam = avgExam / exams.size();
		avgQuiz = avgQuiz / quizzes.size();
		avgAssignment = avgAssignment / assignments.size();
		avgLabs = avgLabs / labs.size();

		finalScore = ((avgExam * .55) + (avgAssignment * .3) + (avgLabs * .075) + (avgQuiz * .075));

		return finalScore;

	}

	/**
	 * Computes this student's letter grade from their final score using the
	 * scale found in the sylabus.
	 *
	 * @return the letter grade as a string, or "N/A" if the student is missing
	 *         scores in any of the four categories
	 */
	public String computeFinalGrade() {
		double studentScore = computeFinalScore();
		String finalGrade = "N/A";

		// checks if any categories are empty and returns N/A if so
		if (exams.size() == 0 || quizzes.size() == 0 || assignments.size() == 0 || labs.size() == 0) {
			return finalGrade;
		}

		if (studentScore >= 93) {
			finalGrade = "A";

		} else if (studentScore >= 90) {
			finalGrade = "A-";

		} else if (studentScore >= 87) {
			finalGrade = "B+";
		} else if (studentScore >= 83) {
			finalGrade = "B";
		} else if (studentScore >= 80) {
			finalGrade = "B-";
		} else if (studentScore >= 77) {
			finalGrade = "C+";
		} else if (studentScore >= 73) {
			finalGrade = "C";
		} else if (studentScore >= 70) {
			finalGrade = "C-";
		} else if (studentScore >= 67) {
			finalGrade = "D+";
		} else if (studentScore >= 63) {
			finalGrade = "D";
		} else if (studentScore >= 60) {
			finalGrade = "D-";
		} else if (studentScore < 60) {
			finalGrade = "E";
		}

		return finalGrade;

	}

	/**
	 * Getter method for this student's contact information.
	 *
	 * @return this student's contact info (of type Type)
	 */
	public Type getContactInfo() {
		return contactInfo;

	}

}
