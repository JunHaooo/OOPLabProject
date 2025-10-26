
import java.util.Scanner;

public class StudentMenu {
    public static void displayMenu(Student student, Scanner scanner) {
        System.out.println("\n--- Student Menu ---");
        System.out.println("1. View Internship Opportunities");
        System.out.println("2. Apply for an Internship");
        System.out.println("3. View My Applications");
        System.out.println("4. Accept Internship Placement");
        System.out.println("5. Request Internship Withdrawal");
        System.out.println("6. Change Password");
        System.out.println("7. Logout");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                InternshipManager.viewAvailableInternships(student);
                break;
            case 2:
                ApplicationManager.applyForInternship(student, scanner);
                break;
            case 3:
                ApplicationManager.viewMyApplications(student);
                break;
            case 4:
                ApplicationManager.acceptInternshipPlacement(student, scanner);
                break;
            case 5:
                ApplicationManager.requestWithdrawal(student, scanner);
                break;
            case 6:
                System.out.print("Enter your old password: ");
                String oldPassword = scanner.nextLine();
                System.out.print("Enter your new password: ");
                String newPassword = scanner.nextLine();
                if (student.changePassword(oldPassword, newPassword)) {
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
