
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Internship implements Serializable {
    private static final long serialVersionUID = 1L;
    private String internshipID;
    private String title;
    private String description;
    private String level;
    private String preferredMajor;
    private Date openingDate;
    private Date closingDate;
    private String status; // Pending, Approved, Rejected, Filled
    private String companyName;
    private String companyRepID;
    private int slots;
    private boolean visible = false;
    private ArrayList<String> applicants = new ArrayList<>();

    public Internship(String title, String description, String level, String preferredMajor, Date openingDate, Date closingDate, String companyName, String companyRepID, int slots) {
        this.internshipID = companyName + "-" + title; // Simple ID generation
        this.title = title;
        this.description = description;
        this.level = level;
        this.preferredMajor = preferredMajor;
        this.openingDate = openingDate;
        this.closingDate = closingDate;
        this.companyName = companyName;
        this.companyRepID = companyRepID;
        this.slots = slots;
        this.status = "Pending"; // Default status
    }

    // Getters and setters for all fields

    public String getInternshipID() {
        return internshipID;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLevel() {
        return level;
    }

    public String getPreferredMajor() {
        return preferredMajor;
    }

    public Date getOpeningDate() {
        return openingDate;
    }

    public Date getClosingDate() {
        return closingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCompanyRepID() {
        return companyRepID;
    }

    public int getSlots() {
        return slots;
    }

    public void setSlots(int slots) {
        this.slots = slots;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public ArrayList<String> getApplicants() {
        return applicants;
    }

    public void addApplicant(String studentID) {
        this.applicants.add(studentID);
    }
}
