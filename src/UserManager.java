
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Manages user-related administrative tasks.
 * <p>
 * This class provides functionality for career center staff to manage user accounts,
 * such as approving or rejecting pending company representative sign-ups.
 * </p>
 */
public class UserManager {
    /**
     * Allows a {@link CareerCenterStaff} member to approve or reject pending
     * {@link CompanyRepresentative} accounts.
     * @param staff The staff member performing the action.
     * @param scanner The scanner to read user input.
     */
    public static void approveRejectReps(CareerCenterStaff staff, Scanner scanner) {
        System.out.println("\n--- Approve/Reject Company Representative Accounts ---");

        Map<String, User> users = App.getUsers();
        List<CompanyRepresentative> pendingReps = new ArrayList<>();
        for (User user : users.values()) {
            if (user instanceof CompanyRepresentative) {
                CompanyRepresentative rep = (CompanyRepresentative) user;
                if (!rep.isApproved()) {
                    pendingReps.add(rep);
                }
            }
        }

        if (pendingReps.isEmpty()) {
            System.out.println("There are no pending company representative accounts to review.");
            return;
        }

        for (int i = 0; i < pendingReps.size(); i++) {
            CompanyRepresentative rep = pendingReps.get(i);
            System.out.println((i + 1) + ". " + rep.getName() + " (" + rep.getCompanyName() + ")");
        }

        System.out.print("Enter the number of the representative to review: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice > 0 && choice <= pendingReps.size()) {
            CompanyRepresentative selectedRep = pendingReps.get(choice - 1);
            System.out.print("Approve or Reject? (A/R): ");
            String decision = scanner.nextLine();
            if (decision.equalsIgnoreCase("A")) {
                selectedRep.approve();
                System.out.println("Company representative approved.");
            } else if (decision.equalsIgnoreCase("R")) {
                // For simplicity, we'll just remove the user. A real application might have a rejected status.
                users.remove(selectedRep.getUserID());
                System.out.println("Company representative rejected and removed.");
            }
        }
    }
}
