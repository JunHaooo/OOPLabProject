import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Handles persistence of data for the Internship Management System.
 * <p>
 * This class is responsible for saving and loading {@link User}, {@link Internship},
 * and {@link Application} objects to and from serialized files. It also provides
 * functionality to initialize users from CSV files when no saved data exists.
 * </p>
 *
 * <p>Data is stored in the "data" folder with separate files for users, internships, and applications.</p>
 * 
 * @see User
 * @see Internship
 * @see Application
 */
public class DataManager {

    /** File path for serialized user data. */
    private static final String USER_DATA_FILE = "data/users.ser";

    /** File path for serialized internship data. */
    private static final String INTERNSHIP_DATA_FILE = "data/internships.ser";

    /** File path for serialized application data. */
    private static final String APPLICATION_DATA_FILE = "data/applications.ser";

    /**
     * Saves the given users map to a file.
     *
     * @param users The map of users to save, keyed by userID.
     */
    public static void saveUsers(Map<String, User> users) {
        try {
            File file = new File(USER_DATA_FILE);
            file.getParentFile().mkdirs();
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(users);
            }
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }

    /**
     * Loads users from the serialized file.
     *
     * @return A map of users keyed by userID. Returns an empty map if no data exists or on error.
     */
    @SuppressWarnings("unchecked")
    public static Map<String, User> loadUsers() {
        File file = new File(USER_DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (Map<String, User>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading user data: " + e.getMessage());
            }
        }
        return new HashMap<>();
    }

    /**
     * Saves a list of internships to a file.
     *
     * @param internships The list of internships to save.
     */
    public static void saveInternships(List<Internship> internships) {
        try {
            File file = new File(INTERNSHIP_DATA_FILE);
            file.getParentFile().mkdirs();
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(internships);
            }
        } catch (IOException e) {
            System.err.println("Error saving internship data: " + e.getMessage());
        }
    }

    /**
     * Loads internships from the serialized file.
     *
     * @return A list of internships. Returns an empty list if no data exists or on error.
     */
    @SuppressWarnings("unchecked")
    public static List<Internship> loadInternships() {
        File file = new File(INTERNSHIP_DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (List<Internship>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading internship data: " + e.getMessage());
            }
        }
        return new ArrayList<>();
    }

    /**
     * Saves a list of applications to a file.
     *
     * @param applications The list of applications to save.
     */
    public static void saveApplications(List<Application> applications) {
        try {
            File file = new File(APPLICATION_DATA_FILE);
            file.getParentFile().mkdirs();
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(applications);
            }
        } catch (IOException e) {
            System.err.println("Error saving application data: " + e.getMessage());
        }
    }

    /**
     * Loads applications from the serialized file.
     *
     * @return A list of applications. Returns an empty list if no data exists or on error.
     */
    @SuppressWarnings("unchecked")
    public static List<Application> loadApplications() {
        File file = new File(APPLICATION_DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (List<Application>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading application data: " + e.getMessage());
            }
        }
        return new ArrayList<>();
    }

    /**
     * Initializes users from CSV files for students, company representatives, and staff.
     * <p>
     * This method reads CSV files with expected column formats and creates corresponding
     * {@link Student}, {@link CompanyRepresentative}, and {@link CareerCenterStaff} objects.
     * All users are stored in a map keyed by their userID.
     * </p>
     *
     * @param studentCsvFile      Path to the student CSV file.
     * @param companyRepCsvFile   Path to the company representative CSV file.
     * @param staffCsvFile        Path to the career staff CSV file.
     * @return A map of all users keyed by userID.
     */
    public static Map<String, User> initializeUsersFromCSV(String studentCsvFile, String companyRepCsvFile,
            String staffCsvFile) {
        Map<String, User> users = new HashMap<>();

        // Initialize students
        try (BufferedReader br = new BufferedReader(new FileReader(studentCsvFile))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                // Expected CSV: UserID,Name,Password,Major,YearOfStudy
                users.put(values[0], new Student(values[0], values[1], "password", values[2], Integer.parseInt(values[3])));
            }
        } catch (IOException e) {
            System.err.println("Error initializing student data from CSV: " + e.getMessage());
        }

        // Initialize company representatives
        try (BufferedReader br = new BufferedReader(new FileReader(companyRepCsvFile))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] a = line.split(",");
                // Expected CSV: UserID,Name,Password,CompanyName,Department,Position
                CompanyRepresentative rep = new CompanyRepresentative(a[0], a[1], "password", a[2], a[3], a[4]);
                users.put(a[0], rep);
            }
        } catch (IOException e) {
            System.err.println("Error initializing company representative data from CSV: " + e.getMessage());
        }

        // Initialize career center staff
        try (BufferedReader br = new BufferedReader(new FileReader(staffCsvFile))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] a = line.split(",");
                // Expected CSV: StaffID,Name,Role,Department,Email
                CareerCenterStaff staff = new CareerCenterStaff(a[0], a[1], "password", a[4]);
                users.put(a[0], staff);
            }
        } catch (IOException e) {
            System.err.println("Error initializing career staff data from CSV: " + e.getMessage());
        }

        return users;
    }
}
