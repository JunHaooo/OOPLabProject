import java.util.ArrayList;
import java.util.Date;

public class CompanyRepresentative extends User {
    private String companyName;
    private String department;
    private String position;
    private ArrayList<InternshipOpportunities> opportunities;
    private static int count = 0;

    public CompanyRepresentative(String name, String password, String company, String department, String pos) {
        super();
        super.setName(name);
        super.setPassword(password);
        this.companyName = company;
        this.department = department;
        this.position = pos;
        this.opportunities = new ArrayList<>();
        count++;
        String x = "CR" + Integer.toString(count);
        super.setUserID(x);
    }

    public void createOpportunity(String title, String description, String level, String preferredMajor, Date openDate, Date closeDate, String status, int slots, boolean bool) {
        InternshipOpportunities temp = new InternshipOpportunities(title, description, level, preferredMajor, openDate, closeDate, status, slots, bool, this);
        opportunities.add(temp);
        return;
    }

    public void approveApplication() {
        
        return;
    }


    @Override
    public String toString() {
        return super.getUserID() + super.getName() + this.companyName;
    }

}
