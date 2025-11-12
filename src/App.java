import java.util.List;
import java.util.Map;
import java.util.Scanner;
/**
 * Main application class for the Internship Placement Management System.
 * <p>
 * This class serves as the entry point for the application. It is responsible for
 * initializing data by loading from serialized files or CSVs, managing the main
 * interactive loop, and handling user login, signup, and logout processes.
 * </p>
 *
 * Main application class for the Internship Placement Management System.
 * Handles user login, signup, and manages the main interactive menu.
 */
public class App {
    /** Map of all users in the system (keyed by userID) */
    private static Map<String, User> users;

    /** List of all internship opportunities */
    private static List<Internship> internships;

    /** List of all internship applications */
    private static List<Application> applications;

    /** The currently logged-in user */
    private static User currentUser = null;

    /**
     * The main method and entry point of the application.
     * Entry point of the application.
     * Loads data, initializes CSV data if needed, and runs the main interactive loop.
     *
     * @param args Command line arguments (userID, password, optional additional input for testing)
     */
    public static void main(String[] args) {
        // Load data or initialize from CSV if data files don't exist
        users = DataManager.loadUsers();
        if (users.isEmpty()) {
            users = DataManager.initializeUsersFromCSV("sample_student_list.csv",
                    "sample_company_representative_list.csv", "sample_staff_list.csv");
            DataManager.saveUsers(users);
        }
        internships = DataManager.loadInternships();
        applications = DataManager.loadApplications();

        // Command-line mode for testing purposes
        if (args.length >= 2) {
            login(args[0], args[1]);
            if (currentUser != null) {
                StringBuilder input = new StringBuilder();
                for (int i = 2; i < args.length; i++) {
                    input.append(args[i]).append(System.lineSeparator());
                }
                Scanner scanner = new Scanner(new java.io.StringReader(input.toString()));
                currentUser.displayMenu(scanner);
                logout(); // Log out after action
            }
            return; // Exit after handling command line arguments
        } 
        
        // Interactive mode
        Scanner scanner = new Scanner(System.in);
        while (true) {
            if (currentUser == null) {
                displayLoginMenu(scanner);
            } else {
                currentUser.displayMenu(scanner); // Loops until user logs out
                logout();
            }
        }
    }

    /**
     * Displays the main login menu and handles user navigation.
     * <p>
     * This menu allows users to select their role for logging in, sign up as a new
     * company representative, or exit the application.
     * </p>
     * Displays the login menu and handles user input for login, signup, or exit.
     *
     * @param scanner Scanner object to read user input
     */
    private static void displayLoginMenu(Scanner scanner) {
        System.out.println("\nWelcome to the Internship Placement Management System!");
        System.out.println("1. Login as Student");
        System.out.println("2. Login as Career Center Staff");
        System.out.println("3. Login as Company Representative");
        System.out.println("4. Sign up as Company Representative");
        System.out.println("5. Exit Program");
        System.out.print("Enter your choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
            case "2":
            case "3":
                System.out.print("User ID: ");
                String userID = scanner.nextLine();
                System.out.print("Password: ");
                String password = scanner.nextLine();
                login(userID, password);
                break;
            case "4":
                signUpAsCompanyRepresentative(scanner);
                break;
            case "5":
                System.out.println("Exiting...");
                logout(); // Save data before exiting
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    /**
     * Handles the sign-up process for a new company representative.
     * <p>
     * Prompts for user details, creates a new {@link CompanyRepresentative} account,
     * and adds it to the system. The new account is set to a pending state,
     * requiring approval from a Career Center Staff member.
     * </p>
     * Handles the signup process for a new company representative.
     *
     * @param scanner Scanner object to read user input
     */
    private static void signUpAsCompanyRepresentative(Scanner scanner) {
        System.out.println("\n--- Company Representative Sign Up ---");
        System.out.print("Enter User ID: ");
        String userID = scanner.nextLine();

        if (users.containsKey(userID)) {
            System.out.println("User ID already exists. Please choose another one.");
            return;
        }

        System.out.print("Enter Your Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        System.out.print("Enter Company Name: ");
        String companyName = scanner.nextLine();
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();
        System.out.print("Enter Position: ");
        String position = scanner.nextLine();

        CompanyRepresentative newRep = new CompanyRepresentative(userID, name, password, companyName, department, position);
        users.put(userID, newRep);

        System.out.println("Sign up successful! Your account is pending approval from the Career Center.");
    }

    /**
     * Attempts to log in a user with the provided credentials.
     * <p>
     * It validates the userID and password against the stored user data. For company
     * representatives, it also checks if their account has been approved. If login is
     * successful, the user is set as the {@code currentUser}.
     * </p>
     * Attempts to log in a user with the given credentials.
     *
     * @param userID   The user's ID
     * @param password The user's password
     */
    private static void login(String userID, String password) {
        User user = users.get(userID);
        if (user != null && user.checkPassword(password)) {
            if (user instanceof CompanyRepresentative && !((CompanyRepresentative) user).isApproved()) {
                System.out.println("Your account is pending approval from the Career Center.");
                return;
            }
            currentUser = user;
            System.out.println("Login successful! Welcome, " + currentUser.getName());
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }

    /**
     * Logs out the currently active user and saves all system data.
     * <p>
     * This method persists the state of users, internships, and applications to
     * their respective serialized files before setting the {@code currentUser} to null.
     * </p>
     * Logs out the current user and saves all data to persistent storage.
     */
    private static void logout() {
        if (currentUser != null) {
            System.out.println("Logging out " + currentUser.getName() + "...");
        }
        DataManager.saveUsers(users);
        DataManager.saveInternships(internships);
        DataManager.saveApplications(applications);
        currentUser = null;
    }

    /**
     * Returns the map of all users in the system.
     * @return Map of all users in the system
     */
    public static Map<String, User> getUsers() {
        return users;
    }

    /**
     * Returns the list of all internships in the system.
     * @return List of all internships
     */
    public static List<Internship> getInternships() {
        return internships;
    }

    /**
     * Returns the list of all applications in the system.
     * @return List of all applications
     */
    public static List<Application> getApplications() {
        return applications;
    }

    /**
     * Returns the currently logged-in user.
     * @return Currently logged-in user, or null if no user is logged in
     */
    public static User getCurrentUser(){
        return currentUser;
    }
}
