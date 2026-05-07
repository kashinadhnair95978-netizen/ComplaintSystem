import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new User(1, "Student");
        Admin admin = new Admin(2, "Admin", "Manager");
        FileManager fileManager = new FileManager("complaints.txt");

        ArrayList<Complaint> allComplaints = new ArrayList<>();

        while (true) {

            System.out.println("\n1. Submit Complaint");
            System.out.println("2. View Complaints");
            System.out.println("3. Update Status");
            System.out.println("4. Save to File");
            System.out.println("5. Load File");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String cat = sc.nextLine();

                    Complaint c = new Complaint(id, desc, new Category(cat));
                    user.addComplaint(c);
                    allComplaints.add(c);
                }

                case 2 -> user.viewComplaints();

                case 3 -> {
                    System.out.print("Enter ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Status: ");
                    String status = sc.nextLine();

                    admin.updateStatus(cid, status, allComplaints);
                }

                case 4 -> fileManager.save(allComplaints);

                case 5 -> fileManager.load();

                case 6 -> System.exit(0);
            }
        }
    }
}