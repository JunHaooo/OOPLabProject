import java.util.Scanner;

public class CompanyRepresentative extends User {
    private String companyName;
    private String department;
    private String position;
    private boolean approved = false;

    public CompanyRepresentative(String userID, String name, String password, String companyName, String department, String position) {
        super(userID, name, password);
        this.companyName = companyName;
        this.department = department;
        this.position = position;
        this.approved = false;
    }

    public String getCompanyName() {
        return companyName;
    }

    public boolean isApproved() {
        return approved;
    }

    public void approve() {
        this.approved = true;
    }

    @Override
    public void displayMenu(Scanner scanner) {
        CompanyRepresentativeMenu.displayMenu(this, scanner);
    }
}
