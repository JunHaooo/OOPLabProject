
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
            users = DataManager.initializeUsersFromCSV("sample_student_list.csv", "sample_company_representative_list.csv");
            DataManager.saveUsers(users);
        }
        internships = DataManager.loadInternships();
        applications = DataManager.loadApplications();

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
                logout();
            }
        } else {
            Scanner scanner = new Scanner(System.in);

            while (true) {
                if (currentUser == null) {
                    System.out.println("Welcome to the Internship Placement Management System!");
                    System.out.print("User ID: ");
                    String userID = scanner.nextLine();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();

                    login(userID, password);
                } else {
                    currentUser.displayMenu(scanner);
                    logout(); // Log out after one action
                }
            }
        }
    }

    private static void login(String userID, String password) {
        User user = users.get(userID);
        if (user != null && user.checkPassword(password)) {
            currentUser = user;
            System.out.println("Login successful! Welcome, " + currentUser.getName());
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }

    private static void logout() {
        System.out.println("Logging out...");
        currentUser = null;
        // Save data on logout
        DataManager.saveUsers(users);
        DataManager.saveInternships(internships);
        DataManager.saveApplications(applications);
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
