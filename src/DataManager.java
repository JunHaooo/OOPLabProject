import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataManager {
    private static final String USER_DATA_FILE = "data/users.ser";
    private static final String INTERNSHIP_DATA_FILE = "data/internships.ser";
    private static final String APPLICATION_DATA_FILE = "data/applications.ser";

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

    @SuppressWarnings("unchecked")
    public static Map<String, User> loadUsers() {
        File file = new File(USER_DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                //System.out.println(ois.readObject());
                return (Map<String, User>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading user data: " + e.getMessage());
            }
        }
        return new HashMap<>();
    }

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

    public static Map<String, User> initializeUsersFromCSV(String studentCsvFile, String companyRepCsvFile,
            String staffCsvFile) {
        Map<String, User> users = new HashMap<>();
        // Read student data
        try (BufferedReader br = new BufferedReader(new FileReader(studentCsvFile))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                // Assuming CSV format: UserID,Name,Password,Major,YearOfStudy
                users.put(values[0], new Student(values[0], values[1], "password", values[2], Integer.parseInt(values[3])));
            }
        } catch (IOException e) {
            System.err.println("Error initializing student data from CSV: " + e.getMessage());
        }

        // Read company representative data
        try (BufferedReader br = new BufferedReader(new FileReader(companyRepCsvFile))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] a = line.split(",");
                // Assuming CSV format: UserID,Name,Password,CompanyName,Department,Position
                CompanyRepresentative rep = new CompanyRepresentative(a[0], a[1], "password", a[2], a[3], a[4]);
                users.put(a[0], rep);
            }
        } catch (IOException e) {
            System.err.println("Error initializing company representative data from CSV: " + e.getMessage());
        }

        // Read staff list data
        try (BufferedReader br = new BufferedReader(new FileReader(staffCsvFile))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] a = line.split(",");
                // Assuming CSV format: StaffID,Name,Role,Department,Email
                CareerCenterStaff staff = new CareerCenterStaff(a[0], a[1], "password", a[4]);
                System.out.println(a[0]);
                System.out.println(a[1]);
                users.put(a[0], staff);
            }
        } catch (IOException e) {
            System.err.println("Error initializing career staff data from CSV: " + e.getMessage());
        }

        return users;
    }
}
