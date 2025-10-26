import java.util.Scanner;

public class CareerCenterStaff extends User {
    private String staffDepartment;

    public CareerCenterStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
    }

    public String getStaffDepartment() {
        return staffDepartment;
    }

    @Override
    public void displayMenu(Scanner scanner) {
        CareerCenterStaffMenu.displayMenu(this, scanner);
    }
}
