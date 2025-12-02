import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;
import java.nio.file.*;

public class FileInspector {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFileChooser chooser = new JFileChooser(new File("src"));
            chooser.setDialogTitle("Select a text file to inspect");
            chooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt", "csv", "java", "md"));
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                File chosen = chooser.getSelectedFile();
                System.out.println("Selected file: " + chosen.getAbsolutePath());
                inspectFile(chosen.toPath());
            } else {
                System.out.println("No file selected. Exiting.");
            }
        });
    }

    private static void inspectFile(Path path) {
        long lineCount = 0;
        long wordCount = 0;
        long charCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            System.out.println("----- File contents -----");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lineCount++;
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] words = trimmed.split("\\s+");
                    wordCount += words.length;
                }
                charCount += line.length();
            }
            System.out.println("----- End of file -----");
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println();
        System.out.println("Summary Report:");
        System.out.println("File name: " + path.getFileName());
        System.out.println("Number of lines: " + lineCount);
        System.out.println("Number of words: " + wordCount);
        System.out.println("Number of characters: " + charCount);
    }
}
