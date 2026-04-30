import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileScan {

    public static void main(String[] args) {

        Path filePath;

        // ✅ Check for command-line argument
        if (args.length > 0) {
            // Use file name from command line
            filePath = Path.of("src", args[0]);
            System.out.println("Using command line argument: " + args[0]);
        } else {
            // Use JFileChooser
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new java.io.File("src"));

            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                filePath = chooser.getSelectedFile().toPath();
            } else {
                System.out.println("No file selected.");
                return;
            }
        }

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        System.out.println("\n=== File Contents ===");

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);

                lineCount++;

                if (!line.trim().isEmpty()) {
                    String[] words = line.trim().split("\\s+");
                    wordCount += words.length;
                }

                charCount += line.length();
            }

            System.out.println("\n=== Summary ===");
            System.out.println("File Name: " + filePath.getFileName());
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}