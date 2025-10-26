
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
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_DATA_FILE))) {
            oos.writeObject(users);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, User> loadUsers() {
        File file = new File(USER_DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (Map<String, User>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return new HashMap<>();
    }

    public static void saveInternships(List<Internship> internships) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(INTERNSHIP_DATA_FILE))) {
            oos.writeObject(internships);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Internship> loadInternships() {
        File file = new File(INTERNSHIP_DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (List<Internship>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return new ArrayList<>();
    }

    public static void saveApplications(List<Application> applications) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(APPLICATION_DATA_FILE))) {
            oos.writeObject(applications);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Application> loadApplications() {
        File file = new File(APPLICATION_DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (List<Application>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return new ArrayList<>();
    }

    public static Map<String, User> initializeUsersFromCSV(String studentCsvFile, String companyRepCsvFile) {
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
            e.printStackTrace();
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
            e.printStackTrace();
        }

        // Add a default career center staff
        users.put("staff", new CareerCenterStaff("staff", "Staff Member", "password", "Career Services"));
        return users;
    }
}
