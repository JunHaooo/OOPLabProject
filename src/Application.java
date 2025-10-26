
import java.io.Serializable;

public class Application implements Serializable {
    private static final long serialVersionUID = 1L;
    private String applicationID;
    private String studentID;
    private String internshipID;
    private String status; // Pending, Successful, Unsuccessful, Accepted, Withdrawn
    private boolean withdrawalRequested = false;

    public Application(String studentID, String internshipID) {
        this.applicationID = studentID + "-" + internshipID;
        this.studentID = studentID;
        this.internshipID = internshipID;
        this.status = "Pending";
    }

    public String getApplicationID() {
        return applicationID;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getInternshipID() {
        return internshipID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isWithdrawalRequested() {
        return withdrawalRequested;
    }

    public void setWithdrawalRequested(boolean withdrawalRequested) {
        this.withdrawalRequested = withdrawalRequested;
    }
}
