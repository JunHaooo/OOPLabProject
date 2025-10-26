
import java.io.Serializable;
import java.util.Scanner;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String userID;
    private String password;
    private String name;

    public User(String userID, String name, String password) {
        this.userID = userID;
        this.name = name;
        this.password = password;
    }

    public String getUserID() {
        return userID;
    }

    public String getName() {
        return name;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if (checkPassword(oldPassword)) {
            setPassword(newPassword);
            return true;
        }
        return false;
    }

    public abstract void displayMenu(Scanner scanner);
}
