import java.util.Scanner;

/**
 * Represents a Career Center Staff member in the Internship Management System.
 * <p>
 * This class extends the {@link User} class and includes information specific
 * to staff members, such as their department. Staff members have special
 * privileges, such as approving company representatives and internship postings,
 * which are accessed through their specific menu.
 * </p>
 *
 * @see User
 * @see CareerCenterStaffMenu
 */
public class CareerCenterStaff extends User {
    private String staffDepartment;

    /**
     * Constructs a new CareerCenterStaff object.
     *
     * @param userID          The unique identifier for the staff member.
     * @param name            The name of the staff member.
     * @param password        The password for the staff member's account.
     * @param staffDepartment The department within the career center where the staff member works.
     */
    public CareerCenterStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
    }

    /**
     * Gets the department of the staff member.
     *
     * @return The department of the staff member.
     */
    public String getStaffDepartment() {
        return staffDepartment;
    }

    @Override
    /**
     * Displays the menu specific to a Career Center Staff member.
     * <p>
     * This method overrides the abstract {@code displayMenu} from the {@link User} class
     * and delegates the menu handling to the {@link CareerCenterStaffMenu} class.
     * </p>
     *
     * @param scanner The {@link Scanner} instance for reading user input from the console.
     */
    public void displayMenu(Scanner scanner) {
        CareerCenterStaffMenu.displayMenu(this, scanner);
    }
}
