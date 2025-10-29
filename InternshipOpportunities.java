
import java.util.Date;
import java.util.ArrayList;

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
    private ArrayList<Application> applications;

    public boolean isEligible(Student x) {
        return true;
    }

    public void addApplication(Application a) {
        return;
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
