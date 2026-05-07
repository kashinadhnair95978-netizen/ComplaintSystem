import java.util.ArrayList;

public class User {
    protected int userId;
    protected String name;
    protected ArrayList<Complaint> complaints;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        this.complaints = new ArrayList<>();
    }

    public void addComplaint(Complaint c) {
        complaints.add(c);
    }

    public ArrayList<Complaint> getComplaints() {
        return complaints;
    }

    public void viewComplaints() {
        for (Complaint c : complaints) {
            System.out.println(c.getDetails()); 
        }
    }
}