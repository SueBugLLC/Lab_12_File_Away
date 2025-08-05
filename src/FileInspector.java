import javax.swing.JFileChooser;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class FileInspector {

    public static void main() {
        main(null);
    }

    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser(new File("src"));
        chooser.setDialogTitle("Select a text file");
        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        Path filePath = chooser.getSelectedFile().toPath();
        int lines = 0, words = 0, chars = 0;

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8);) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lines++;
                String[] tokens = line.trim().isEmpty()
                        ? new String[0]
                        : line.trim().split("\\s+");
                words += tokens.length;
                chars += line.length();
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("\nSummary Report");
        System.out.println("--------------");
        System.out.println("File:       " + filePath.getFileName());
        System.out.println("Lines:      " + lines);
        System.out.println("Words:      " + words);
        System.out.println("Characters: " + chars);
    }
}