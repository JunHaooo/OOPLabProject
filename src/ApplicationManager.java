
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Manages all operations related to internship applications.
 * <p>
 * This class provides functionality for students to apply for internships,
 * view their application statuses, and manage their placements. It also allows
 * company representatives to view and process applications for their internships,
 * and for career center staff to handle withdrawal requests.
 * </p>
 */
public class ApplicationManager {
    /**
     * Guides a student through the process of applying for an internship.
     * Displays available internships and validates student eligibility before submission.
     * @param student The student who is applying.
     * @param scanner The scanner to read user input.
     */
    public static void applyForInternship(Student student, Scanner scanner) {
        System.out.println("\n--- Apply for Internship ---");

        // Check if the student has already reached the application limit
        long applicationCount = App.getApplications().stream()
                                     .filter(app -> app.getStudentID().equals(student.getUserID()))
                                     .count();
        if (applicationCount >= 3) {
            System.out.println("You have already applied for 3 internships, which is the maximum allowed.");
            return;
        }

        // First, show the student which internships are available to them.
        boolean hasAvailableInternships = InternshipManager.viewAvailableInternships(student);

        // If no internships are available, there's nothing to apply for.
        if (!hasAvailableInternships) {
            return;
        }

        System.out.print("Enter the title of the internship you want to apply for: ");
        String internshipTitle = scanner.nextLine();

        List<Internship> allInternships = App.getInternships();
        Internship selectedInternship = null;
        for (Internship internship : allInternships) {
            if (internship.getTitle().equalsIgnoreCase(internshipTitle) && internship.getStatus().equals("Approved") && internship.isVisible()) {
                selectedInternship = internship;
                break;
            }
        }

        if (selectedInternship != null) {
            // Check if the student has already applied for this internship
            for (Application existingApp : App.getApplications()) {
                if (existingApp.getStudentID().equals(student.getUserID()) &&
                    existingApp.getInternshipID().equals(selectedInternship.getInternshipID())) {
                    System.out.println("You have already applied for this internship.");
                    return;
                }
            }

            // Re-check eligibility for applying
            boolean majorMatch = selectedInternship.getPreferredMajor().equalsIgnoreCase(student.getMajor());
            boolean isBasicLevel = selectedInternship.getLevel().equalsIgnoreCase("Basic");
            int yearOfStudy = student.getYearOfStudy();
            boolean isEligible = false;

            if (majorMatch) {
                // Year 3 and above can apply for any level.
                // Year 1 & 2 can only apply for Basic level.
                isEligible = (yearOfStudy >= 3) || (yearOfStudy <= 2 && isBasicLevel);
            }

            if (isEligible) {
                Application newApplication = new Application(student.getUserID(), selectedInternship.getInternshipID());
                App.getApplications().add(newApplication);
                selectedInternship.addApplicant(student.getUserID());
                System.out.println("Application submitted successfully.");
            } else {
                System.out.println("You are not eligible to apply for this internship based on your year of study or major.");
            }
        } else {
            System.out.println("Internship not found or not available.");
        }
    }

    /**
     * Displays all applications submitted by the current student, along with their status.
     * @param student The student whose applications are to be viewed.
     */
    public static void viewMyApplications(Student student) {
        System.out.println("\n--- My Applications ---");
        List<Application> allApplications = App.getApplications();
        boolean found = false;
        for (Application application : allApplications) {
            if (application.getStudentID().equals(student.getUserID())) {
                // Find the internship to display its title
                Internship internship = null;
                for (Internship i : App.getInternships()) {
                    if (i.getInternshipID().equals(application.getInternshipID())) {
                        internship = i;
                        break;
                    }
                }
                if (internship != null) {
                    System.out.println("Internship: " + internship.getTitle());
                    System.out.println("Status: " + application.getStatus());
                    System.out.println("--------------------------------");
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("You have not submitted any applications.");
        }
    }

    /**
     * Displays all applications submitted for the internships created by a company representative.
     * It lists applicants for each internship posting.
     * @param rep The company representative whose internship applications are to be viewed.
     */
    public static void viewApplicationsForMyInternships(CompanyRepresentative rep) {
        System.out.println("\n--- Applications for My Internships ---");
        List<Internship> myInternships = new ArrayList<>();
        for (Internship internship : App.getInternships()) {
            if (internship.getCompanyRepID().equals(rep.getUserID())) {
                myInternships.add(internship);
            }
        }

        if (myInternships.isEmpty()) {
            System.out.println("You have no internships with applications.");
            return;
        }

        for (Internship internship : myInternships) {
            System.out.println("Internship: " + internship.getTitle());
            System.out.println("Applicants:");
            boolean foundApplicants = false;
            for (String studentID : internship.getApplicants()) {
                User student = App.getUsers().get(studentID);
                if (student != null) {
                    System.out.println("- " + student.getName() + " (" + student.getUserID() + ")");
                    foundApplicants = true;
                }
            }
            if (!foundApplicants) {
                System.out.println("  No applications for this internship yet.");
            }
        }
    }

    /**
     * Allows a company representative to approve or reject an application for one of their internships.
     * Approval is contingent on the number of available slots.
     * @param rep The company representative managing the application.
     * @param scanner The scanner to read user input.
     */
    public static void approveRejectApplication(CompanyRepresentative rep, Scanner scanner) {
        System.out.println("\n--- Approve/Reject Application ---");

        // First, display applications for the representative's internships
        viewApplicationsForMyInternships(rep);

        System.out.print("Enter the student ID of the application to approve/reject: ");
        String studentID = scanner.nextLine();

        System.out.print("Enter the internship title: ");
        String internshipTitle = scanner.nextLine();

        Application targetApplication = null;
        Internship targetInternship = null;

        for (Internship internship : App.getInternships()) {
            if (internship.getCompanyRepID().equals(rep.getUserID()) && internship.getTitle().equalsIgnoreCase(internshipTitle)) {
                targetInternship = internship;
                break;
            }
        }

        if (targetInternship != null) {
            for (Application application : App.getApplications()) {
                if (application.getStudentID().equals(studentID) && application.getInternshipID().equals(targetInternship.getInternshipID())) {
                    targetApplication = application;
                    break;
                }
            }
        } else {
            System.out.println("Internship not found or does not belong to you.");
            return;
        }

        if (targetApplication != null) {
            System.out.print("Approve or Reject? (A/R): ");
            String decision = scanner.nextLine();
            if (decision.equalsIgnoreCase("A")) {
                // Check if there are available slots before approving
                long acceptedCount = 0;
                for (Application a : App.getApplications()) {
                    if (a.getInternshipID().equals(targetInternship.getInternshipID()) && (a.getStatus().equals("Successful") || a.getStatus().equals("Accepted"))) {
                        acceptedCount++;
                    }
                }
                
                if (acceptedCount < targetInternship.getSlots()) {
                    targetApplication.setStatus("Successful");
                    System.out.println("Application approved.");
                } else {
                    System.out.println("Cannot approve application. All slots for this internship are already filled.");
                }
            } else if (decision.equalsIgnoreCase("R")) {
                targetApplication.setStatus("Unsuccessful");
                System.out.println("Application rejected.");
            } else {
                System.out.println("Invalid decision. Application status unchanged.");
            }
        } else {
            System.out.println("Application not found for the specified student and internship.");
        }
    }

    /**
     * Allows a student to accept a successful internship placement.
     * Upon acceptance, all other applications from the student are automatically withdrawn.
     * If the accepted internship becomes full, its status is updated to "Filled".
     * @param student The student accepting the placement.
     * @param scanner The scanner to read user input.
     */
    public static void acceptInternshipPlacement(Student student, Scanner scanner) {
        System.out.println("\n--- Accept Internship Placement ---");

        // Display successful applications
        System.out.println("Your successful applications:");
        List<Application> successfulApplications = new ArrayList<>();
        for (Application application : App.getApplications()) {
            if (application.getStudentID().equals(student.getUserID()) && application.getStatus().equals("Successful")) {
                successfulApplications.add(application);
                Internship internship = null;
                for (Internship i : App.getInternships()) {
                    if (i.getInternshipID().equals(application.getInternshipID())) {
                        internship = i;
                        break;
                    }
                }
                if (internship != null) {
                    System.out.println("- " + internship.getTitle());
                }
            }
        }

        if (successfulApplications.isEmpty()) {
            System.out.println("You have no successful applications to accept.");
            return;
        }

        System.out.print("Enter the title of the internship you want to accept: ");
        String internshipTitle = scanner.nextLine();

        Application acceptedApplication = null;
        for (Application application : successfulApplications) {
            Internship internship = null;
            for (Internship i : App.getInternships()) {
                if (i.getInternshipID().equals(application.getInternshipID()) && i.getTitle().equalsIgnoreCase(internshipTitle)) {
                    internship = i;
                    break;
                }
            }
            if (internship != null) {
                acceptedApplication = application;
                break;
            }
        }

        if (acceptedApplication != null) {
            // Update the status of the accepted application
            acceptedApplication.setStatus("Accepted");

            // Withdraw all other applications
            for (Application application : App.getApplications()) {
                if (application.getStudentID().equals(student.getUserID()) && !application.getApplicationID().equals(acceptedApplication.getApplicationID())) {
                    application.setStatus("Withdrawn");
                }
            }

            // Update the internship status to Filled if all slots are filled
            Internship acceptedInternship = null;
            for (Internship internship : App.getInternships()) {
                if (internship.getInternshipID().equals(acceptedApplication.getInternshipID())) {
                    acceptedInternship = internship;
                }

                // Remove the applicants from the internship
                ArrayList<String> applicants = internship.getApplicants();
                for (int i=0; i<applicants.size(); i++) {
                    String applicant = applicants.get(i);

                    if (applicant.equalsIgnoreCase(student.getUserID())) {
                        applicants.remove(i);
                    }
                }
            }
            if (acceptedInternship != null) {
                acceptedInternship.setSlots(acceptedInternship.getSlots() - 1);
                if (acceptedInternship.getSlots() == 0) {
                    acceptedInternship.setStatus("Filled");
                    acceptedInternship.setVisible(false); // Automatically hide when filled
                }
            }

            System.out.println("Internship placement accepted. All other applications have been withdrawn.");
        } else {
            System.out.println("Internship not found.");
        }
    }

    /**
     * Allows a student to submit a request to withdraw from an internship application.
     * The request must be approved by the Career Center.
     * @param student The student requesting the withdrawal.
     * @param scanner The scanner to read user input.
     */
    public static void requestWithdrawal(Student student, Scanner scanner) {
        System.out.println("\n--- Request Internship Withdrawal ---");

        // Display student's applications
        viewMyApplications(student);

        System.out.print("Enter the title of the internship you want to withdraw from: ");
        String internshipTitle = scanner.nextLine();

        Application targetApplication = null;
        for (Application application : App.getApplications()) {
            if (application.getStudentID().equals(student.getUserID())) {
                Internship internship = null;
                for (Internship i : App.getInternships()) {
                    if (i.getInternshipID().equals(application.getInternshipID()) && i.getTitle().equalsIgnoreCase(internshipTitle)) {
                        internship = i;
                        break;
                    }
                }
                if (internship != null) {
                    targetApplication = application;
                    break;
                }
            }
        }

        if (targetApplication != null) {
            if (targetApplication.getStatus().equalsIgnoreCase("Accepted")) {
                targetApplication.setWithdrawalRequested(true);
                System.out.println("Withdrawal request submitted. It is pending approval from the Career Center.");
            } else {
                System.out.println("You can only request to withdraw from an 'Accepted' internship placement.");
            }
        } else {
            System.out.println("Application not found.");
        }
    }

    /**
     * Allows Career Center Staff to approve or reject a student's withdrawal request.
     * If a withdrawal from an "Accepted" application is approved, the slot in the
     * internship is freed up.
     * @param staff The staff member processing the request.
     * @param scanner The scanner to read user input.
     */
    public static void approveRejectWithdrawal(CareerCenterStaff staff, Scanner scanner) {
        System.out.println("\n--- Approve/Reject Withdrawal Requests ---");

        List<Application> withdrawalRequests = new ArrayList<>();
        for (Application application : App.getApplications()) {
            if (application.isWithdrawalRequested()) {
                withdrawalRequests.add(application);
            }
        }

        if (withdrawalRequests.isEmpty()) {
            System.out.println("There are no pending withdrawal requests.");
            return;
        }

        for (int i = 0; i < withdrawalRequests.size(); i++) {
            Application application = withdrawalRequests.get(i);
            User student = App.getUsers().get(application.getStudentID());
            Internship internship = null;
            for (Internship j : App.getInternships()) {
                if (j.getInternshipID().equals(application.getInternshipID())) {
                    internship = j;
                    break;
                }
            }
            if (student != null && internship != null) {
                System.out.println((i + 1) + ". " + student.getName() + " - " + internship.getTitle());
            }
        }

        System.out.print("Enter the number of the withdrawal request to review: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice > 0 && choice <= withdrawalRequests.size()) {
            Application selectedApplication = withdrawalRequests.get(choice - 1);
            System.out.print("Approve or Reject? (A/R): ");
            String decision = scanner.nextLine();
            if (decision.equalsIgnoreCase("A")) {
                String originalStatus = selectedApplication.getStatus();
                selectedApplication.setStatus("Withdrawn");
                selectedApplication.setWithdrawalRequested(false); // Reset the request flag

                // Find the corresponding internship to potentially update its slots
                Internship internshipToUpdate = null;
                for (Internship i : App.getInternships()) {
                    if (i.getInternshipID().equals(selectedApplication.getInternshipID())) {
                        internshipToUpdate = i;
                        break;
                    }
                }

                // If the student had accepted the placement, the slot should be freed up
                if (internshipToUpdate != null && originalStatus.equals("Accepted")) {
                    internshipToUpdate.setSlots(internshipToUpdate.getSlots() + 1);
                    if (internshipToUpdate.getStatus().equals("Filled")) {
                        internshipToUpdate.setStatus("Approved");
                        internshipToUpdate.setVisible(true); // Make it visible again
                    }
                }
                System.out.println("Withdrawal approved.");
            } else if (decision.equalsIgnoreCase("R")) {
                selectedApplication.setWithdrawalRequested(false); // Reset the request flag
                System.out.println("Withdrawal rejected.");
            } else {
                System.out.println("Invalid decision. No action taken.");
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }
}