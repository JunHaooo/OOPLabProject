import java.util.Scanner;

public class CompanyRepresentativeMenu {
    public static void displayMenu(CompanyRepresentative rep, Scanner scanner) {
        while (true) { // Loop until user logs out
            System.out.println("\n--- Company Representative Menu ---");
            System.out.println("1. Create Internship Opportunity");
            System.out.println("2. View My Internship Opportunities");
            System.out.println("3. View Applications for My Internships");
            System.out.println("4. Approve/Reject Applications");
            System.out.println("5. Toggle Internship Visibility");
            System.out.println("6. Change Password");
            System.out.println("7. Delete An Internship Opportunity");
            System.out.println("8. Logout");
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
                    InternshipManager.createInternship(rep, scanner);
                    break;
                case 2:
                    InternshipManager.viewMyInternships(rep);
                    break;
                case 3:
                    ApplicationManager.viewApplicationsForMyInternships(rep);
                    break;
                case 4:
                    ApplicationManager.approveRejectApplication(rep, scanner);
                    break;
                case 5:
                    InternshipManager.toggleInternshipVisibility(rep, scanner);
                    break;
                case 6:
                    System.out.print("Enter your old password: ");
                    String oldPassword = scanner.nextLine();
                    System.out.print("Enter your new password: ");
                    String newPassword = scanner.nextLine();
                    if (rep.changePassword(oldPassword, newPassword)) {
                        System.out.println("Password changed successfully.");
                    } else {
                        System.out.println("Incorrect old password.");
                    }
                    break;
                case 7:
                    InternshipManager.deleteInternship(rep, scanner);
                    break;
                case 8:
                    return; // Logout
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}