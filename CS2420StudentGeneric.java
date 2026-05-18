package assign02;

import java.util.ArrayList;

import assign02.CS2420Student.AssignmentCategory;

public class CS2420StudentGeneric<Type> extends UofUStudent {

	private String firstName;
	private String lastName;
	private int uNID;
	private Type contactInfo;
	private ArrayList<Double> exams = new ArrayList<Double>();
	private ArrayList<Double> quizzes = new ArrayList<Double>();
	private ArrayList<Double> assignments = new ArrayList<Double>();
	private ArrayList<Double> labs = new ArrayList<Double>();
	


	enum AssignmentCategory {
		EXAM, QUIZ, ASSIGNMENT, LAB
	}

	public CS2420StudentGeneric(String firstName, String lastName, int uNID, Type contactInfo) {
		super(firstName, lastName, uNID);
		this.contactInfo = contactInfo;

	}

	public void addScore(double score, String category) {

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
			break;
		}

		
		
	}

	public double computeFinalScore() {
		double avgExam = 0;
		double avgQuiz = 0;
		double avgAssignment = 0;
		double avgLabs = 0;

		if (exams.size() == 0 || quizzes.size() == 0 || assignments.size() == 0 || labs.size() == 0) {
			return 0.0;

		}

		double finalScore;

		for (int i = 0; i < exams.size(); i++) {
			avgExam += exams.get(i);
		}

		avgExam = avgExam / exams.size();
		

		for (int i = 0; i < quizzes.size(); i++) {
			avgQuiz += quizzes.get(i);
		}

		avgQuiz = avgQuiz / quizzes.size();
		

		for (int i = 0; i < assignments.size(); i++) {
			avgAssignment += assignments.get(i);
		}

		avgAssignment = avgAssignment / assignments.size();

		for (int i = 0; i < labs.size(); i++) {
			avgLabs += labs.get(i);
		}

		avgLabs = avgLabs / labs.size();


		finalScore = ((avgExam * .55) + (avgAssignment * .3) + (avgLabs * .075) + (avgQuiz * .075));

		return finalScore;

	}

	public String computeFinalGrade() {
		double studentScore = computeFinalScore();
		String finalGrade = "N/A";
		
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

	public Type getContactInfo() {
		return contactInfo;

	}

	

}
