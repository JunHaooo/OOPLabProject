import java.util.Scanner;

public class CareerCenterStaffMenu {
    public static void displayMenu(CareerCenterStaff staff, Scanner scanner) {
        while (true) { // Loop until user logs out
            System.out.println("\n--- Career Center Staff Menu ---");
            System.out.println("1. Approve/Reject Company Representative Accounts");
            System.out.println("2. Approve/Reject Internship Opportunities");
            System.out.println("3. View All Internships");
            System.out.println("4. Generate Reports");
            System.out.println("5. Approve/Reject Withdrawal Requests");
            System.out.println("6. Change Password");
            System.out.println("7. Logout");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    UserManager.approveRejectReps(staff, scanner);
                    break;
                case 2:
                    InternshipManager.approveRejectInternships(staff, scanner);
                    break;
                case 3:
                    InternshipManager.viewAllInternships(staff);
                    break;
                case 4:
                    InternshipManager.generateReports(staff, scanner);
                    break;
                case 5:
                    ApplicationManager.approveRejectWithdrawal(staff, scanner);
                    break;
                case 6:
                    System.out.print("Enter your old password: ");
                    String oldPassword = scanner.nextLine();
                    System.out.print("Enter your new password: ");
                    String newPassword = scanner.nextLine();
                    if (staff.changePassword(oldPassword, newPassword)) {
                        System.out.println("Password changed successfully.");
                    } else {
                        System.out.println("Incorrect old password.");
                    }
                    break;
                case 7:
                    return; // Logout
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}