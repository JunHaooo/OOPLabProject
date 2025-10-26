import java.util.Scanner;

public class Student extends User {
    private String major;
    private int yearOfStudy;

    public Student(String userID, String name, String password, String major, int yearOfStudy) {
        super(userID, name, password);
        this.major = major;
        this.yearOfStudy = yearOfStudy;
    }

    public String getMajor() {
        return major;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    @Override
    public void displayMenu(Scanner scanner) {
        StudentMenu.displayMenu(this, scanner);
    }
}
