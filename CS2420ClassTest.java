package assign02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Random;

/**
 * This class contains tests for CS2420Class.
 * 
 * @author CS 2420 course staff and Jonathan Moses, Jaron Burton
 * @version 2026-05-18
 */
public class CS2420ClassTest {

    private CS2420Class emptyClass, verySmallClass, smallClass, largeUniformClass;
    
    /**
     * helper method to generate random scores for veryLargeClass
     * @return a double between 50.0 and 100.0
     */
    private double generateScore() {
    	return 50.0 + (50 * Math.random()); 
    }
    
    /**
     * Helper method that sets up a very large class. Scores are randomly generated. 
     * Names are randomly generated. 
     *
     * @return a fully populated CS2420Class
     */
    private CS2420Class veryLargeClassSetup() {
    	String[] firstNameArray = {"Jon", "Jane", "Albert", "Jaron", "Jeff", "Annie" };
    	String[] lastNameArray = { "Deer", "Doe", "Wilson", "Williams", "Alfred", "Jefferson"};
    	String[] categories = { "assignment", "exam", "lab", "quiz" };

    	CS2420Class veryLargeClass = new CS2420Class();
    	for (int i = 0; i < 100; i++) {
    		String firstName = firstNameArray[(int) (Math.random() * firstNameArray.length)];
    		String lastName = lastNameArray[(int) (Math.random() * lastNameArray.length)];
    		int uNID = 1000000 + i;
    		EmailAddress email = new EmailAddress(firstName.toLowerCase() + i, "gmail.com");
    		CS2420Student student = new CS2420Student(firstName, lastName, uNID, email);
    		for (String category : categories) {
    			student.addScore(generateScore(), category);
    		}
    		veryLargeClass.addStudent(student);
    	}
    	return veryLargeClass;
    }

    @BeforeEach
    void setUp() throws Exception {
        emptyClass = new CS2420Class();

        verySmallClass = new CS2420Class();
        verySmallClass.addStudent(new CS2420Student("Jane", "Doe", 1010101, new EmailAddress("hi", "gmail.com")));
        verySmallClass.addStudent(new CS2420Student("Drew", "Hall", 2323232, new EmailAddress("howdy", "gmail.com")));
        verySmallClass.addStudent(new CS2420Student("Riley", "Nguyen", 4545454, new EmailAddress("hello", "gmail.com")));

        smallClass = new CS2420Class();
        smallClass.addAll("src/assign02/a_small_2420_class.txt");
        

        Random random = new Random();

        largeUniformClass = new CS2420Class();
        for (int uNID = 0; uNID < 1000; uNID++) {
            String firstName = Integer.toString(random.nextInt());
            String lastName = Integer.toString(random.nextInt());
            CS2420Student nextStudent = new CS2420Student(firstName, lastName, uNID,
                    new EmailAddress("hi", "gmail.com"));
            nextStudent.addScore(100, "assignment");
            nextStudent.addScore(100, "lab");
            nextStudent.addScore(100, "quiz");
            nextStudent.addScore(100, "exam");
            largeUniformClass.addStudent(nextStudent);
        }
    }

    // Empty CS 2420 class tests
    // --------------------------------------------------------------------------

    @Test
    public void testEmptyLookupUNID() {
        assertNull(emptyClass.lookup(1234567));
    }

    @Test
    public void testEmptyLookupContactInfo() {
        ArrayList<CS2420Student> students = emptyClass.lookup(new EmailAddress("hello", "gmail.com"));
        assertEquals(0, students.size());
    }

    @Test
    public void testEmptyAddScore() {
        // ensure no exceptions thrown
        emptyClass.addScore(1234567, 100, "assignment");
    }

    @Test
    public void testEmptyClassAverage() {
        assertEquals(0, emptyClass.computeClassAverage(), 0);
    }

    @Test
    public void testEmptyContactList() {
        ArrayList<EmailAddress> contactList = emptyClass.getContactList();
        assertEquals(0, contactList.size());
    }

    // Very small CS 2420 class tests
    // --------------------------------------------------------------------

    @Test
    public void testVerySmallLookupUNID() {
        UofUStudent expected = new UofUStudent("Drew", "Hall", 2323232);
        CS2420Student actual = verySmallClass.lookup(2323232);
        assertEquals(expected, actual);
    }

    @Test
    public void testVerySmallMissingStudent() {
        CS2420Student actual = verySmallClass.lookup(-1);
        assertEquals(null, actual);
    }

    @Test
    public void testVerySmallLookupContactInfo() {
        UofUStudent expectedStudent = new UofUStudent("Riley", "Nguyen", 4545454);
        ArrayList<CS2420Student> actualStudents = verySmallClass.lookup(new EmailAddress("hello", "gmail.com"));
        assertEquals(1, actualStudents.size());
        assertEquals(expectedStudent, actualStudents.get(0));
    }

    @Test
    public void testVerySmallLookupMissingContactInfo() {
        ArrayList<CS2420Student> matchingStudents = verySmallClass.lookup(new EmailAddress("xyz", "missing.com"));
        assertEquals(0, matchingStudents.size());
    }

    @Test
    public void testVerySmallAddDuplicateStudent() {
        boolean actual = verySmallClass
                .addStudent(new CS2420Student("Jane", "Doe", 1010101, new EmailAddress("hi", "gmail.com")));
        assertFalse(actual);
    }

    @Test
    public void testVerySmallAddNewStudent() {
        boolean actual = verySmallClass
                .addStudent(new CS2420Student("Jane", "Doe", 1010100, new EmailAddress("hi", "gmail.com")));
        assertTrue(actual);
    }

    @Test
    public void testVerySmallDummyFinalScore() {
        double averageScore1 = verySmallClass.computeClassAverage();
        verySmallClass.addScore(-1, 1000, "xyz");
        double averageScore2 = verySmallClass.computeClassAverage();
        assertEquals(averageScore1, averageScore2);
    }

    @Test
    public void testVerySmallStudentFinalScore0() {
        CS2420Student student = verySmallClass.lookup(2323232);
        student.addScore(86.5, "assignment");
        student.addScore(75, "exam");
        student.addScore(89.2, "quiz");
        assertEquals(0, student.computeFinalScore(), 0);
    }

    @Test
    public void testVerySmallStudentFinalGradeNA() {
        CS2420Student student = verySmallClass.lookup(2323232);
        student.addScore(86.5, "assignment");
        student.addScore(75, "exam");
        student.addScore(100, "lab");
        assertEquals("N/A", student.computeFinalGrade());
    }

    @Test
    public void testVerySmallStudentFinalScore() {
        CS2420Student student = verySmallClass.lookup(2323232);
        student.addScore(86.5, "assignment");
        student.addScore(55, "exam");
        student.addScore(90, "lab");
        student.addScore(89.2, "quiz");
        student.addScore(99, "assignment");
        student.addScore(80, "lab");
        student.addScore(77.7, "quiz");
        assertEquals(70.70875, student.computeFinalScore(), 0.001);
    }

    @Test
    public void testVerySmallStudentFinalGrade() {
        CS2420Student student = verySmallClass.lookup(2323232);
        student.addScore(86.5, "assignment");
        student.addScore(75, "exam");
        student.addScore(90, "lab");
        student.addScore(89.2, "quiz");
        student.addScore(99, "assignment");
        student.addScore(80, "lab");
        student.addScore(77.7, "quiz");
        assertEquals("B-", student.computeFinalGrade());
    }

    @Test
    public void testVerySmallStudentComputeScoreTwice() {
        CS2420Student student = verySmallClass.lookup(2323232);
        student.addScore(86.5, "assignment");
        student.addScore(75, "exam");
        student.addScore(90, "lab");
        student.addScore(89.2, "quiz");
        student.addScore(99, "assignment");
        student.addScore(80, "lab");
        student.addScore(77.7, "quiz");
        student.computeFinalScore();
        student.addScore(70, "lab");
        student.addScore(54.5, "exam");
        assertEquals(75.69625, student.computeFinalScore(), 0.001);
    }

    @Test
    public void testVerySmallUpdateName() {
        verySmallClass.lookup(1010101).updateName("John", "Doe");
        ArrayList<CS2420Student> students = verySmallClass.lookup(new EmailAddress("hi", "gmail.com"));

        assertEquals("John", students.get(0).getFirstName());
        assertEquals("Doe", students.get(0).getLastName());
    }

    // Small CS 2420 class tests
    // -------------------------------------------------------------------------

    @Test
    public void testSmallLookupContactInfo() {
        UofUStudent expectedStudent1 = new UofUStudent("Kennedy", "Miller", 888888);
        UofUStudent expectedStudent2 = new UofUStudent("Taylor", "Miller", 999999);

        ArrayList<CS2420Student> actualStudents = smallClass.lookup(new EmailAddress("we_love_puppies", "geemail.com"));
        assertEquals(2, actualStudents.size());
        assertTrue(actualStudents.contains(expectedStudent1));
        assertTrue(actualStudents.contains(expectedStudent2));
    }

    @Test
    public void testSmallGetContactList() {
        ArrayList<EmailAddress> actual = smallClass.getContactList();
        assertEquals(9, actual.size());
    }

    @Test
    public void testSmallStudentFinalScore() {
        CS2420Student student = smallClass.lookup(333333);
        assertEquals(95.6509, student.computeFinalScore(), 0.001);
    }

    @Test
    public void testSmallComputeClassAverage() {
        assertEquals(77.51706, smallClass.computeClassAverage(), 0.001);
    }

    // Large CS 2420 class tests

    @Test
    public void testLargeUniformClassContactInfo() {
        ArrayList<CS2420Student> withEmail = largeUniformClass.lookup(new EmailAddress("hi", "gmail.com"));
        assertEquals(1000, withEmail.size());
    }

    @Test
    public void testLargeUniformFinalScore() {
        assertEquals(100, largeUniformClass.computeClassAverage());
    }
    
    @Test
    public void testInvalidCategoryNoCrash() {
        CS2420Student student = verySmallClass.lookup(2323232);
        assertDoesNotThrow(() -> {
            student.addScore(100, "banana");
        });
    }

    @Test
    public void testBoundaryA() {
        CS2420Student s = new CS2420Student("A", "A", 1, new EmailAddress("a", "a.com"));
        
        s.addScore(93, "exam");
        s.addScore(93, "assignment");
        s.addScore(93, "lab");
        s.addScore(93, "quiz");
        
        assertEquals("A", s.computeFinalGrade());
    }

    @Test
    public void testEmptyAfterBadOperations() {
        emptyClass.addScore(-1, 500, "invalid");
        assertEquals(0, emptyClass.computeClassAverage());
    }

    @Test
    public void testRepeatedDuplicateStudents() {
        CS2420Student s = new CS2420Student("A", "B", 123, new EmailAddress("x", "x.com"));
        
        assertTrue(verySmallClass.addStudent(s));
        assertFalse(verySmallClass.addStudent(s));
        assertFalse(verySmallClass.addStudent(s));
    }

    @Test
    public void testLookupStillWorksAfterNameChange() {
        CS2420Student s = verySmallClass.lookup(1010101);
        s.updateName("New", "Name");

        assertEquals(1010101, verySmallClass.lookup(1010101).getUNID());
    }

    // Very Large Class tests
    
    @Test
    public void testVeryLargeAllStudentsAdded() {
        CS2420Class veryLargeClass = veryLargeClassSetup();
        for (int uNID = 1000000; uNID < 1000100; uNID++) {
            assertNotNull(veryLargeClass.lookup(uNID));
        }
        assertEquals(100, veryLargeClass.getContactList().size());
    }

    @Test
    public void testVeryLargeClassAverageInRange() {
        CS2420Class veryLargeClass = veryLargeClassSetup();
        double average = veryLargeClass.computeClassAverage();
        assertTrue(average >= 50 && average <= 100,
                "expected class average between 50 and 100, got " + average);
    }

}