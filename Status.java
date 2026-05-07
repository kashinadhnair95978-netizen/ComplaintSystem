import java.time.LocalDate;

public class Status {

    private String status;
    private LocalDate updatedDate;

    public Status(String status) {
        this.status = status;
        this.updatedDate = LocalDate.now();
    }

    public void changeStatus(String newStatus) {
        this.status = newStatus;
        this.updatedDate = LocalDate.now();
    }

    public String getStatus() {
        return status + " (Updated: " + updatedDate + ")";
    }
}