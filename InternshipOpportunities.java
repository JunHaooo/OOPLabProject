
import java.util.Date;

public class InternshipOpportunities {
    private String title;
    private String description;
    private String level;
    private String preferredMajor;
    private Date openDate;
    private Date closeDate;
    private String status;
    private int slots;
    private boolean visible;
    private CompanyRepresentative repInCharge;
    //private ArrayList<Application> applications;
    //
    //public boolean isEligible(Student x) {
    //    return true;
    //}
    //
    //public void addApplication(Application a) {
    //    return;
    //}

    public InternshipOpportunities(String title, String description, String level, String preferredMajor, Date openDate, Date closeDate, String status, int slots, boolean bool, CompanyRepresentative rep) {
        this.title = title;
        this.description = description;
        this.level = level;
        this.preferredMajor = preferredMajor;
        this.openDate = openDate;
        this.closeDate = closeDate;
        this.status = status;
        this.slots = slots;
        this.visible = bool;
        this.repInCharge = rep;
    }

    public CompanyRepresentative getRepresentative() {
        return this.repInCharge;
    }


    public void fillSlot() {
        slots-= 1;
    }

    public void toggleVisibility() {
        if (visible) {
            visible = false;
        } else {
            visible = true;
        }
    }


}
