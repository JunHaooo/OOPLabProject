
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class InternshipManager {
    public static void createInternship(CompanyRepresentative rep, Scanner scanner) {
        System.out.print("Enter Internship Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Internship Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Internship Level (Basic, Intermediate, Advanced): ");
        String level = scanner.nextLine();

        System.out.print("Enter Preferred Major: ");
        String preferredMajor = scanner.nextLine();

        System.out.print("Enter Number of Slots: ");
        int slots = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        SimpleDateFormat formatter = new SimpleDateFormat("dd-mm-yy");
        System.out.print("Enter start date (dd-mm-yy): ");
        String startDateStr = scanner.nextLine();
        System.out.print("Enter end date (dd-mm-yy): ");
        String endDateStr = scanner.nextLine();
        Date startDate, endDate;
        try {
            startDate = formatter.parse(startDateStr);
            endDate = formatter.parse(endDateStr);
        } catch (ParseException e) {
            System.out.println("Ensure the format is right!");
            return;
        }


        // For simplicity, we'll use current date as opening and a fixed future date as closing
        //Date openingDate = new Date();
        //Date closingDate = new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 30); // 30 days from now

        Internship newInternship = new Internship(title, description, level, preferredMajor, startDate, endDate, rep.getCompanyName(), rep.getUserID(), slots);
        App.getInternships().add(newInternship);
        System.out.println("Internship opportunity created successfully. It is pending approval from the Career Center.");
    }

    public static void toggleInternshipVisibility(CompanyRepresentative rep, Scanner scanner) {
        System.out.println("\n--- Toggle Internship Visibility ---");

        // Display the representative's internships
        viewMyInternships(rep);

        System.out.print("Enter the title of the internship to toggle visibility: ");
        String internshipTitle = scanner.nextLine();

        Internship targetInternship = null;
        for (Internship internship : App.getInternships()) {
            if (internship.getCompanyRepID().equals(rep.getUserID()) && internship.getTitle().equalsIgnoreCase(internshipTitle)) {
                targetInternship = internship;
                break;
            }
        }

        if (targetInternship != null) {
            targetInternship.setVisible(!targetInternship.isVisible());
            System.out.println("Internship visibility toggled to: " + (targetInternship.isVisible() ? "On" : "Off"));
        } else {
            System.out.println("Internship not found.");
        }
    }

    public static void viewMyInternships(CompanyRepresentative rep) {
        System.out.println("\n--- My Internship Opportunities ---");
        List<Internship> allInternships = App.getInternships();
        boolean found = false;
        for (Internship internship : allInternships) {
            if (internship.getCompanyRepID().equals(rep.getUserID())) {
                System.out.println("Title: " + internship.getTitle());
                System.out.println("Status: " + internship.getStatus());
                System.out.println("--------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("You have not created any internship opportunities.");
        }
    }

    public static void approveRejectInternships(CareerCenterStaff staff, Scanner scanner) {
        System.out.println("\n--- Approve/Reject Internship Opportunities ---");
        List<Internship> allInternships = App.getInternships();
        List<Internship> pendingInternships = new ArrayList<>();
        for (Internship internship : allInternships) {
            if (internship.getStatus().equals("Pending")) {
                pendingInternships.add(internship);
            }
        }

        if (pendingInternships.isEmpty()) {
            System.out.println("There are no pending internship opportunities to review.");
            return;
        }

        for (int i = 0; i < pendingInternships.size(); i++) {
            Internship internship = pendingInternships.get(i);
            System.out.println((i + 1) + ". " + internship.getTitle() + " (" + internship.getCompanyName() + ")");
        }

        System.out.print("Enter the number of the internship to review: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice > 0 && choice <= pendingInternships.size()) {
            Internship selectedInternship = pendingInternships.get(choice - 1);
            System.out.print("Approve or Reject? (A/R): ");
            String decision = scanner.nextLine();
            if (decision.equalsIgnoreCase("A")) {
                selectedInternship.setStatus("Approved");
                System.out.println("Internship approved.");
            } else if (decision.equalsIgnoreCase("R")) {
                selectedInternship.setStatus("Rejected");
                System.out.println("Internship rejected.");
            }
        }
    }

    public static boolean viewAvailableInternships(Student student) {
        System.out.println("\n--- Available Internship Opportunities ---");
        List<Internship> allInternships = App.getInternships();
        boolean found = false;
        for (Internship internship : allInternships) {
            Date today = new Date();
            if (internship.getStatus().equals("Approved") && internship.isVisible() && today.after(internship.getOpeningDate()) && today.before(internship.getClosingDate())) {
                // Further filtering based on student's year and major can be added here
                System.out.println("Title: " + internship.getTitle());
                System.out.println("Company: " + internship.getCompanyName());
                System.out.println("Description: " + internship.getDescription());
                System.out.println("Level: " + internship.getLevel());
                System.out.println("Preferred Major: " + internship.getPreferredMajor());
                System.out.println("--------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("There are no available internship opportunities at the moment.");
        }
        return found;
    }

    public static void viewAllInternships(CareerCenterStaff staff) {
        System.out.println("\n--- All Internship Opportunities ---");
        List<Internship> allInternships = App.getInternships();
        if (allInternships.isEmpty()) {
            System.out.println("There are no internship opportunities.");
            return;
        }
        Date today = new Date();
        for (Internship internship : allInternships) {
            if (today.after(internship.getOpeningDate()) && today.before(internship.getClosingDate())) {
                System.out.println("Title: " + internship.getTitle());
                System.out.println("Company: " + internship.getCompanyName());
                System.out.println("Status: " + internship.getStatus());
                System.out.println("--------------------------------");
            }
        }
    }

    public static void generateReports(CareerCenterStaff staff, Scanner scanner) {
        System.out.println("\n--- Generate Reports ---");
        System.out.println("1. Filter by Status");
        System.out.println("2. Filter by Preferred Major");
        System.out.println("3. Filter by Internship Level");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        List<Internship> allInternships = App.getInternships();

        switch (choice) {
            case 1:
                System.out.print("Enter Status (Pending, Approved, Rejected, Filled): ");
                String status = scanner.nextLine();
                for (Internship internship : allInternships) {
                    if (internship.getStatus().equalsIgnoreCase(status)) {
                        System.out.println("- " + internship.getTitle() + " (" + internship.getCompanyName() + ")");
                    }
                }
                break;
            case 2:
                System.out.print("Enter Preferred Major: ");
                String major = scanner.nextLine();
                for (Internship internship : allInternships) {
                    if (internship.getPreferredMajor().equalsIgnoreCase(major)) {
                        System.out.println("- " + internship.getTitle() + " (" + internship.getCompanyName() + ")");
                    }
                }
                break;
            case 3:
                System.out.print("Enter Internship Level (Basic, Intermediate, Advanced): ");
                String level = scanner.nextLine();
                for (Internship internship : allInternships) {
                    if (internship.getLevel().equalsIgnoreCase(level)) {
                        System.out.println("- " + internship.getTitle() + " (" + internship.getCompanyName() + ")");
                    }
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    public static void toggleInternshipVisibility(CompanyRepresentative rep) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Toggle Internship Visibility ---");

        // Display the representative's internships
        viewMyInternships(rep);

        System.out.print("Enter the title of the internship to toggle visibility: ");
        String internshipTitle = scanner.nextLine();

        Internship targetInternship = null;
        for (Internship internship : App.getInternships()) {
            if (internship.getCompanyRepID().equals(rep.getUserID()) && internship.getTitle().equalsIgnoreCase(internshipTitle)) {
                targetInternship = internship;
                break;
            }
        }

        if (targetInternship != null) {
            targetInternship.setVisible(!targetInternship.isVisible());
            System.out.println("Internship visibility toggled to: " + (targetInternship.isVisible() ? "On" : "Off"));
        } else {
            System.out.println("Internship not found.");
        }
    }

    public static void deleteInternship(CompanyRepresentative rep) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Toggle Internship Visibility ---");

        // Display the representative's internships
        viewMyInternships(rep);

        System.out.print("Enter the title of the internship to delete: ");
        String internshipTitle = scanner.nextLine();

        Internship targetInternship = null;
        for (Internship internship : App.getInternships()) {
            if (internship.getCompanyRepID().equals(rep.getUserID()) && internship.getTitle().equalsIgnoreCase(internshipTitle)) {
                targetInternship = internship;
                break;
            }
        }

        if (targetInternship != null) {
            rep.getInternship().remove(targetInternship);
            System.out.println("Internship removed: " + targetInternship.getTitle());
            App.getInternships().remove(targetInternship);
        } else {
            System.out.println("Internship not found.");
        }
    }
}
