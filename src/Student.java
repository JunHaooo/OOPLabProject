import java.util.Scanner;

/**
 * Represents a Student user in the Internship Management System.
 * <p>
 * This class extends the {@link User} class and includes information specific
 * to students, such as their academic major and year of study. Students can
 * view available internships, apply for them, and manage their applications
 * through their dedicated menu.
 * </p>
 *
 * @see User
 * @see StudentMenu
 * @see Application
 */
public class Student extends User {
    private String major;
    private int yearOfStudy;

    /**
     * Constructs a new Student object.
     *
     * @param userID      The unique identifier for the student.
     * @param name        The name of the student.
     * @param password    The password for the student's account.
     * @param major       The academic major of the student.
     * @param yearOfStudy The student's current year of study.
     */
    public Student(String userID, String name, String password, String major, int yearOfStudy) {
        super(userID, name, password);
        this.major = major;
        this.yearOfStudy = yearOfStudy;
    }

    /**
     * Gets the academic major of the student.
     * @return The student's major.
     */
    public String getMajor() {
        return major;
    }

    /**
     * Gets the student's current year of study.
     * @return The year of study.
     */
    public int getYearOfStudy() {
        return yearOfStudy;
    }

    @Override
    /**
     * Displays the menu specific to a Student user.
     * <p>
     * This method overrides the abstract {@code displayMenu} from the {@link User} class
     * and delegates the menu handling to the {@link StudentMenu} class.
     * </p>
     *
     * @param scanner The {@link Scanner} instance for reading user input from the console.
     */
    public void displayMenu(Scanner scanner) {
        StudentMenu.displayMenu(this, scanner);
    }
}
