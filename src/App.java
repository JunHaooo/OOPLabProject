import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class App {
    private static Map<String, User> users;
    private static List<Internship> internships;
    private static List<Application> applications;
    private static User currentUser = null;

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

        // This part of the code for command-line arguments seems to be for testing purposes.
        // It will perform one action and then exit.
        if (args.length >= 2) {
            login(args[0], args[1]);
            if (currentUser != null) {
                // Create a single string from the remaining arguments
                StringBuilder input = new StringBuilder();
                for (int i = 2; i < args.length; i++) {
                    input.append(args[i]).append(System.lineSeparator());
                }
                // Create a single Scanner from a StringReader
                Scanner scanner = new Scanner(new java.io.StringReader(input.toString()));
                currentUser.displayMenu(scanner);
                logout(); // Log out after the action
            }
            return; // Exit after handling command line arguments
        } 
        
        // Interactive mode
        Scanner scanner = new Scanner(System.in);
        while (true) {
            if (currentUser == null) {
                displayLoginMenu(scanner);
            } else {
                currentUser.displayMenu(scanner); // This method now loops until the user chooses to logout
                logout(); // The user has chosen to logout from their menu
            }
        }
    }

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

    private static void logout() {
        if (currentUser != null) {
            System.out.println("Logging out " + currentUser.getName() + "...");
        }
        // Save data
        DataManager.saveUsers(users);
        DataManager.saveInternships(internships);
        DataManager.saveApplications(applications);
        currentUser = null; // Reset current user
    }

    // Getters for data to be accessed by other classes
    public static Map<String, User> getUsers() {
        return users;
    }

    public static List<Internship> getInternships() {
        return internships;
    }

    public static List<Application> getApplications() {
        return applications;
    }

     public static User getCurrentUser(){
        return currentUser;
    }
}
