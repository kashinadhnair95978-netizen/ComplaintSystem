import java.util.ArrayList;

public class Admin extends User {

    private String role;

    public Admin(int userId, String name, String role) {
        super(userId, name);
        this.role = role;
    }

    public void updateStatus(int complaintId, String newStatus, ArrayList<Complaint> list) {
        for (Complaint c : list) {
            if (c.getId() == complaintId) {
                c.updateStatus(newStatus);
                System.out.println("Status updated!");
                return;
            }
        }
        System.out.println("Complaint not found!");
    }
}