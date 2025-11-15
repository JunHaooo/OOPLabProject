
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * Manages all operations related to internships.
 * <p>
 * This class provides functionality for company representatives to create,
 * manage, and delete internship opportunities. It also allows career center
 * staff to approve, reject, and view all internships, and for students to
 * view available internships based on specific eligibility rules.
 * </p>
 */
public class InternshipManager {
    /**
     * Guides a company representative through creating a new internship opportunity.
     * @param rep The company representative creating the internship.
     * @param scanner The scanner to read user input.
     */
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

        String level;
        while (true) {
            System.out.print("Enter Internship Level (Basic, Intermediate, Advanced): ");
            level = scanner.nextLine();
            if (level.equalsIgnoreCase("basic") | level.equalsIgnoreCase("intermediate") | level.equalsIgnoreCase("advanced"))
            break;
        }

        System.out.print("Enter Preferred Major: ");
        String preferredMajor = scanner.nextLine();

        int slots;
        while (true) {
            System.out.print("Enter Number of Slots (1-10): ");
            try {
                slots = Integer.parseInt(scanner.nextLine());
                if (slots >= 1 && slots <= 10) {
                    break; // Exit loop if input is valid
                } else {
                    System.out.println("Invalid range. Please enter a number between 1 and 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }

        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
        System.out.print("Enter application opening date (dd-MM-yyyy): ");
        String openingDateStr = scanner.nextLine();
        System.out.print("Enter application closing date (dd-MM-yyyy): ");
        String closingDateStr = scanner.nextLine();
        Date openingDate, closingDate;
        try {
            // Be more forgiving with date format by allowing '/' as a separator
            openingDateStr = openingDateStr.replace('/', '-');
            closingDateStr = closingDateStr.replace('/', '-');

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

    /**
     * Toggles the visibility of an internship created by a company representative.
     * @param rep The company representative who owns the internship.
     * @param scanner The scanner to read user input.
     */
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

    /**
     * Displays all internships created by the current company representative.
     * @param rep The company representative whose internships are to be viewed.
     */
    public static void viewMyInternships(CompanyRepresentative rep) {
        System.out.println("\n--- My Internship Opportunities ---");
        List<Internship> allInternships = App.getInternships();
        boolean found = false;
        for (Internship internship : allInternships) {
            if (internship.getCompanyRepID().equals(rep.getUserID())) {
                System.out.println("Title: " + internship.getTitle());
                System.out.println("Status: " + internship.getStatus());
                System.out.println("Slots: " + internship.getSlots());
                System.out.println("Visibility: " + (internship.isVisible() ? "On" : "Off"));
                System.out.println("--------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("You have not created any internship opportunities.");
        }
    }

    /**
     * Allows Career Center Staff to approve or reject pending internship opportunities.
     * @param staff The staff member performing the approval/rejection.
     * @param scanner The scanner to read user input.
     */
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

    /**
     * Displays available internships to a student based on their major and year of study.
     * Implements business rules such as major matching and level restrictions for junior students.
     * @param student The student viewing the internships.
     * @return {@code true} if there are available internships to show, {@code false} otherwise.
     */
    public static boolean viewAvailableInternships(Student student) {
        System.out.println("\n--- Available Internship Opportunities ---");
        List<Internship> allInternships = App.getInternships();
        boolean found = false;
        Date today;
        try {
            // Get today's date and strip the time component for accurate date-only comparison
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            today = sdf.parse(sdf.format(new Date()));
        } catch (ParseException e) {
            // This should not happen, but as a fallback, use the date with time
            today = new Date();
        }

        for (Internship internship : allInternships) {
            // Base conditions for an internship to be visible
            boolean isAvailable = internship.getStatus().equals("Approved") && 
                                  internship.isVisible() && 
                                  (today.equals(internship.getOpeningDate()) || today.after(internship.getOpeningDate())) && 
                                  !today.after(internship.getClosingDate());

            if (isAvailable) {
                // Rule: Internship must match student's major
                boolean majorMatch = internship.getPreferredMajor().equalsIgnoreCase(student.getMajor());
                if (!majorMatch) continue; // Skip if major doesn't match

                // Eligibility Rules based on Year of Study
                int yearOfStudy = student.getYearOfStudy();
                boolean isBasicLevel = internship.getLevel().equalsIgnoreCase("Basic");
                boolean isEligible;

                // Year 3 and above can see any level.
                // Year 1 & 2 can only see Basic level.
                isEligible = (yearOfStudy >= 3) || (yearOfStudy <= 2 && isBasicLevel);

                if (!isEligible) {
                    continue;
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

    /**
     * Displays a list of all internships in the system for Career Center Staff.
     * @param staff The staff member viewing the internships.
     */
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

    /**
     * Generates and displays reports of internships filtered by status, major, or level.
     * @param staff The staff member generating the report.
     * @param scanner The scanner to read user input for filter criteria.
     */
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

    /**
     * Allows a company representative to delete one of their internship postings.
     * This action also removes all associated applications from the system.
     * @param rep The company representative deleting the internship.
     * @param scanner The scanner to read user input.
     */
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