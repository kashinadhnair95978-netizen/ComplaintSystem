import java.time.LocalDate;

public class Complaint implements ComplaintHandler {
    private int id;
    private String description;
    private LocalDate date;
    private Category category;
    private Status status;

    public Complaint(int id, String description, Category category) {
        this.id = id;
        this.description = description;
        this.date = LocalDate.now();
        this.category = category;
        this.status = new Status("Pending");
    }

    public int getId() {
        return id;
    }

    public void updateStatus(String newStatus) {
        status.changeStatus(newStatus);
    }

    // Used by server to display properly
    public String getDetails() {
        return "Description: " + description + "<br>" +
               "Category: " + category.getCategory() + "<br>" +
               "Status: " + status.getStatus();
    }

    // Interface implementation (ABSTRACTION)
    @Override
    public void processComplaint() {
        System.out.println("Processing complaint ID: " + id);
    }
}