import java.io.*;

public abstract class User {
    private String userID;
    private String name;
    private String password;
    
    // Regular constructor, getters, setters...
    

    public String getName() { return this.name; }
    public String getPassword() { return this.password; }
    public String getUserID() { return this.userID; }
    public void setName(String name) { this.name = name; }
    public void setPassword(String password) { this.password = password; }
    public void setUserID(String id) { this.userID = id; }
    
    /**
     * Converts user data to CSV format for file storage
     * @return CSV string representation
     */
    public String toCSV() {
        return userID + "," + name + "," + password;
    }
    
    /**
     * Creates a User object from CSV data
     * @param csvLine Line from CSV file
     * @return User object 
     */
    public static User fromCSV(String csvLine) {
        String[] data = csvLine.split(",");
        // Parse and create appropriate user type
        return null; // Subclasses implement this
    }

    // Example utility methods for saving/reading users
    public static void saveToFile(User user, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(user.toCSV());
            writer.newLine();
        }
    }

    public static User readFirstFromFile(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();
            if (line == null) return null;
            return User.fromCSV(line);
        }
    }
}

// //Save to file
// FileWriter writer = new FileWriter("users.txt");
// writer.write(user.toCSV() + "\n");
// writer.close();

// //Read from file
// BufferedReader reader = new BufferedReader(new FileReader("users.txt"));
// String line = reader.readLine();
// User user = User.fromCSV(line);