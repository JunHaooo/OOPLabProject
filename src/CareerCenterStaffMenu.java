import java.util.Scanner;

/**
 * Provides the menu interface and functionalities for {@link CareerCenterStaff} users.
 * <p>
 * This class defines the interactive console-based menu that allows career center
 * staff to manage company representatives, internships, withdrawal requests, and
 * generate reports. It acts as the control hub for all staff-related operations
 * within the Internship Management System.
 * </p>
 *
 * <p>Available menu options include:</p>
 * <ul>
 *   <li>Approve or reject company representative accounts</li>
 *   <li>Approve or reject internship opportunities</li>
 *   <li>View all internship postings</li>
 *   <li>Generate reports</li>
 *   <li>Approve or reject withdrawal requests</li>
 *   <li>Change account password</li>
 *   <li>Logout</li>
 * </ul>
 *
 */
public class CareerCenterStaffMenu {

    /**
     * Displays the career center staff menu and processes user input.
     * <p>
     * This method repeatedly presents a list of options to the staff user
     * until they choose to log out. It delegates specific actions such as
     * approving internships, managing representatives, and processing withdrawals
     * to their respective manager classes.
     * </p>
     *
     * @param staff   The {@link CareerCenterStaff} currently logged in.
     * @param scanner The {@link Scanner} used for capturing user input.
     */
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
