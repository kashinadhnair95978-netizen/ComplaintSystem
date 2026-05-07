import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private final String fileName;

    public FileManager(String fileName) {
        this.fileName = fileName;
    }

    public void save(ArrayList<Complaint> list) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Complaint c : list) {
                writer.write(c.getDetails());
                writer.newLine();
            }
            System.out.println("Data saved!");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void load() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("File Data:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}