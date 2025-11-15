import java.util.ArrayList;
import java.util.Scanner;

/**
 * Represents a Company Representative in the Internship Management System.
 * <p>
 * This class extends the {@link User} class and includes information specific
 * to a representative of a company, such as their company name, department, and position.
 * A representative's account must be approved by a {@link CareerCenterStaff} member
 * before they can log in and create internship opportunities.
 * </p>
 *
 * @see User
 * @see Internship
 * @see CompanyRepresentativeMenu
 */
public class CompanyRepresentative extends User {
    private String companyName;
    private String department;
    private String position;
    private boolean approved = false;
    /**
     * @deprecated This field is not actively used; internship data is managed globally in {@link App}.
     * Internships are retrieved by filtering the global list by {@code companyRepID}.
     */
    @Deprecated
    private ArrayList<Internship> internships;

    /**
     * Constructs a new CompanyRepresentative object.
     * <p>
     * Upon creation, the representative's account is set to an unapproved state
     * ({@code approved = false}) and requires manual approval from the Career Center.
     * </p>
     *
     * @param userID      The unique identifier for the representative.
     * @param name        The name of the representative.
     * @param password    The password for the representative's account.
     * @param companyName The name of the company the representative works for.
     * @param department  The department in which the representative works.
     * @param position    The job position of the representative.
     */
    public CompanyRepresentative(String userID, String name, String password, String companyName, String department, String position) {
        super(userID, name, password);
        this.companyName = companyName;
        this.department = department;
        this.position = position;
        this.approved = false;
        this.internships = new ArrayList<>();
    }

    /**
     * Gets the name of the company the representative belongs to.
     *
     * @return The company name.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Gets the list of internships associated with this representative.
     * @deprecated This method returns a local list that is not synchronized with the main application data.
     *             Use {@code App.getInternships()} and filter by {@code companyRepID} instead.
     * @return An ArrayList of {@link Internship} objects.
     */
    @Deprecated
    public ArrayList<Internship> getInternships() {
        return this.internships;
    }

    /**
     * Checks if the representative's account has been approved by the Career Center.
     *
     * @return {@code true} if the account is approved, {@code false} otherwise.
     */
    public boolean isApproved() {
        return approved;
    }

    /**
     * Sets the representative's account status to approved.
     * This action is typically performed by a {@link CareerCenterStaff} member.
     */
    public void approve() {
        this.approved = true;
    }

    /**
     * Displays the menu specific to a Company Representative.
     * <p>
     * This method overrides the abstract {@code displayMenu} from the {@link User} class
     * and delegates the menu handling to the {@link CompanyRepresentativeMenu} class.
     * </p>
     *
     * @param scanner The {@link Scanner} instance for reading user input from the console.
     */
    @Override
    public void displayMenu(Scanner scanner) {
        CompanyRepresentativeMenu.displayMenu(this, scanner);
    }
}
