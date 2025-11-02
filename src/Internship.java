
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
        return this.internshipID;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getLevel() {
        return this.level;
    }

    public String getPreferredMajor() {
        return this.preferredMajor;
    }

    public Date getOpeningDate() {
        return this.openingDate;
    }

    public Date getClosingDate() {
        return this.closingDate;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public String getCompanyRepID() {
        return this.companyRepID;
    }

    public int getSlots() {
        return this.slots;
    }

    public void setSlots(int slots) {
        this.slots = slots;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public ArrayList<String> getApplicants() {
        return this.applicants;
    }

    public void addApplicant(String studentID) {
        this.applicants.add(studentID);
    }
}
