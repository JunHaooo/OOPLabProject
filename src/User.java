
import java.io.Serializable;
import java.util.Scanner;

/**
 * Represents the abstract base class for all users in the Internship Management System.
 * <p>
 * This class provides the fundamental properties and functionalities common to all
 * user types, such as {@link Student}, {@link CompanyRepresentative}, and
 * {@link CareerCenterStaff}. It includes user identification, authentication,
 * and a contract for displaying a user-specific menu.
 * </p>
 *
 * @see Student
 * @see CompanyRepresentative
 * @see CareerCenterStaff
 */
public abstract class User implements Serializable {
    /** Unique identifier for serialization to ensure class compatibility. */
    private static final long serialVersionUID = 1L;
    /** The unique identifier for the user (e.g., student ID, employee ID). */
    private String userID;
    /** The user's password for authentication. */
    private String password;
    /** The full name of the user. */
    private String name;

    /**
     * Constructs a new User with the specified details.
     *
     * @param userID   The unique identifier for the user.
     * @param name     The name of the user.
     * @param password The password for the user's account.
     */
    public User(String userID, String name, String password) {
        this.userID = userID;
        this.name = name;
        this.password = password;
    }

    /**
     * Gets the unique identifier of the user.
     *
     * @return The user's ID.
     */
    public String getUserID() {
        return userID;
    }

    /**
     * Gets the name of the user.
     *
     * @return The user's full name.
     */
    public String getName() {
        return name;
    }

    /**
     * Checks if the provided password matches the user's stored password.
     *
     * @param password The password to check.
     * @return {@code true} if the password is correct, {@code false} otherwise.
     */
    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    /**
     * Sets a new password for the user. This method directly overwrites the old password.
     *
     * @param newPassword The new password to set.
     */
    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    /**
     * Changes the user's password after verifying the old password.
     *
     * @param oldPassword The user's current password.
     * @param newPassword The new password to set.
     * @return {@code true} if the password was changed successfully, {@code false} if the old password was incorrect.
     */
    public boolean changePassword(String oldPassword, String newPassword) {
        if (checkPassword(oldPassword)) {
            setPassword(newPassword);
            return true;
        }
        return false;
    }

    /**
     * Displays the interactive menu specific to the user's role.
     * <p>
     * This is an abstract method that must be implemented by all concrete subclasses
     * to provide role-specific functionality (e.g., a student menu, a staff menu).
     * </p>
     * @param scanner The {@link Scanner} instance for reading user input from the console.
     */
    public abstract void displayMenu(Scanner scanner);
}
