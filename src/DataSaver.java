import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class DataSaver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> records = new ArrayList<>();
        int idCounter = 1;

        System.out.println("Welcome to DataSaver!");
        System.out.println("Enter your data below. Type QUIT as the first name to stop.\n");

        while (true) {
            System.out.print("First Name (or QUIT to finish): ");
            String firstName = sc.nextLine().trim();
            if (firstName.equalsIgnoreCase("QUIT")) break;

            System.out.print("Last Name: ");
            String lastName = sc.nextLine().trim();

            String id = String.format("%06d", idCounter++);
            System.out.print("Email: ");
            String email = sc.nextLine().trim();

            System.out.print("Year of Birth (YYYY): ");
            String year = sc.nextLine().trim();

            String record = String.join(", ", firstName, lastName, id, email, year);
            records.add(record);
            System.out.println("✅ Record added.\n");
        }

        System.out.print("Enter filename to save (without .csv): ");
        String filename = sc.nextLine().trim() + ".csv";

        Path outputPath = Paths.get("src", filename);

        try {
            Files.write(outputPath, records, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("\n✅ Data saved to: " + outputPath.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("❌ Error writing file: " + e.getMessage());
        }
    }
}