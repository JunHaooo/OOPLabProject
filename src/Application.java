import java.io.Serializable;

/**
 * Represents a student's application for an internship opportunity.
 * Stores information about the student, internship, application status,
 * and whether a withdrawal has been requested.
 */
public class Application implements Serializable {
    /** Serial version UID for serialization */
    private static final long serialVersionUID = 1L;

    /** Unique ID of the application (studentID-internshipID) */
    private String applicationID;

    /** ID of the student who submitted the application */
    private String studentID;

    /** ID of the internship being applied for */
    private String internshipID;

    /** Status of the application (Pending, Successful, Unsuccessful, Accepted, Withdrawn) */
    private String status;

    /** Flag indicating whether the student has requested withdrawal */
    private boolean withdrawalRequested = false;

    /**
     * Constructs a new Application for a given student and internship.
     * Initializes the status to "Pending".
     *
     * @param studentID    The ID of the student submitting the application
     * @param internshipID The ID of the internship being applied for
     */
    public Application(String studentID, String internshipID) {
        this.applicationID = studentID + "-" + internshipID;
        this.studentID = studentID;
        this.internshipID = internshipID;
        this.status = "Pending";
    }

    /**
     * @return The unique ID of the application
     */
    public String getApplicationID() {
        return applicationID;
    }

    /**
     * @return The ID of the student who submitted this application
     */
    public String getStudentID() {
        return studentID;
    }

    /**
     * @return The ID of the internship being applied for
     */
    public String getInternshipID() {
        return internshipID;
    }

    /**
     * @return The current status of the application
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the status of the application.
     *
     * @param status New status (e.g., Pending, Successful, Unsuccessful, Accepted, Withdrawn)
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return True if the student has requested withdrawal, false otherwise
     */
    public boolean isWithdrawalRequested() {
        return withdrawalRequested;
    }

    /**
     * Sets whether the student has requested withdrawal.
     *
     * @param withdrawalRequested True if withdrawal is requested, false otherwise
     */
    public void setWithdrawalRequested(boolean withdrawalRequested) {
        this.withdrawalRequested = withdrawalRequested;
    }
}
