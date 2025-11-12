
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class InternshipManager {
    public static void createInternship(CompanyRepresentative rep, Scanner scanner) {
        // Edge Case: Check if the representative has already created 5 internships.
        long internshipCount = App.getInternships().stream()
                                    .filter(i -> i.getCompanyRepID().equals(rep.getUserID()))
                                    .count();
        if (internshipCount >= 5) {
            System.out.println("You have reached the maximum limit of 5 internship creations.");
            return;
        }

        System.out.print("Enter Internship Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Internship Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Internship Level (Basic, Intermediate, Advanced): ");
        String level = scanner.nextLine();

        System.out.print("Enter Preferred Major: ");
        String preferredMajor = scanner.nextLine();

        System.out.print("Enter Number of Slots: ");
        int slots = -1;
        try {
            slots = Integer.parseInt(scanner.nextLine());
            if (slots > 10) {
                System.out.println("The number of slots cannot exceed 10.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number for slots.");
            return;
        }

        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
        System.out.print("Enter application opening date (dd-MM-yyyy): ");
        String openingDateStr = scanner.nextLine();
        System.out.print("Enter application closing date (dd-MM-yyyy): ");
        String closingDateStr = scanner.nextLine();
        Date openingDate, closingDate;
        try {
            openingDate = formatter.parse(openingDateStr);
            closingDate = formatter.parse(closingDateStr);
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use dd-MM-yyyy.");
            return;
        }


        // For simplicity, we'll use current date as opening and a fixed future date as closing
        //Date openingDate = new Date();
        //Date closingDate = new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 30); // 30 days from now

        Internship newInternship = new Internship(title, description, level, preferredMajor, openingDate, closingDate, rep.getCompanyName(), rep.getUserID(), slots);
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
                selectedInternship.setVisible(true); // Automatically make it visible
                System.out.println("Internship approved.");
            } else if (decision.equalsIgnoreCase("R")) {
                selectedInternship.setStatus("Rejected");
                selectedInternship.setVisible(false); // A rejected internship should not be visible
                System.out.println("Internship rejected.");
            }
        }
    }

    public static boolean viewAvailableInternships(Student student) {
        System.out.println("\n--- Available Internship Opportunities ---");
        List<Internship> allInternships = App.getInternships();
        boolean found = false;
        Date today = new Date();
        for (Internship internship : allInternships) {
            // Base conditions for an internship to be visible
            boolean isAvailable = internship.getStatus().equals("Approved") && 
                                  internship.isVisible() && 
                                  !today.before(internship.getOpeningDate()) && 
                                  !today.after(internship.getClosingDate());

            if (isAvailable) {
                // Rule: Internship must match student's major
                boolean majorMatch = internship.getPreferredMajor().equalsIgnoreCase(student.getMajor());
                if (!majorMatch) continue; // Skip if major doesn't match

                // Rule: Year 1 & 2 can only see 'Basic' level internships
                boolean isJunior = student.getYearOfStudy() <= 2;
                boolean isBasicLevel = internship.getLevel().equalsIgnoreCase("Basic");

                if (isJunior && !isBasicLevel) {
                    continue; // Skip if junior student and internship is not basic
                }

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

        for (Internship internship : allInternships) {
            System.out.println("Title: " + internship.getTitle());
            System.out.println("Company: " + internship.getCompanyName());
            System.out.println("Status: " + internship.getStatus());
            System.out.println("Visibility: " + (internship.isVisible() ? "On" : "Off"));
            System.out.println("--------------------------------");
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
                break;
        }
    }

    public static void deleteInternship(CompanyRepresentative rep, Scanner scanner) {
        System.out.println("\n--- Delete Internship Opportunity ---");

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
            // Remove the internship
            App.getInternships().remove(targetInternship);

            // Remove associated applications
            List<Application> applicationsToRemove = new ArrayList<>();
            String internshipIdToRemove = targetInternship.getInternshipID();
            for (Application app : App.getApplications()) {
                if (app.getInternshipID().equals(internshipIdToRemove)) {
                    applicationsToRemove.add(app);
                }
            }
            App.getApplications().removeAll(applicationsToRemove);

            System.out.println("Internship and all associated applications have been deleted.");
        } else {
            System.out.println("Internship not found.");
        }
    }
}