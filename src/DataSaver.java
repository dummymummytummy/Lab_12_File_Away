import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class DataSaver {
    public static void main(String[] args) {
        List<String> records = new ArrayList<>();
        int idCounter = 1;

        System.out.println("=== Data Saver ===");

        do {
            String first = SafeInput.getNonZeroLenString("First name");
            String last = SafeInput.getNonZeroLenString("Last name");
            String id = String.format("%06d", idCounter);
            String email = SafeInput.getRegExString("Email", "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$", "Invalid email");
            int yob = SafeInput.getInt("Year of birth", 1900, 2025);

            String csv = String.join(", ", first, last, id, email, Integer.toString(yob));
            records.add(csv);

            System.out.println("Record added: " + csv);
            idCounter++;

        } while (SafeInput.getYNConfirm("Add another record?"));

        String fileNamePrompt = SafeInput.getNonZeroLenString("Enter output file name (without extension)");
        if (!fileNamePrompt.toLowerCase().endsWith(".csv")) {
            fileNamePrompt = fileNamePrompt + ".csv";
        }

        Path outPath = Paths.get("src", fileNamePrompt);
        try {
            if (outPath.getParent() != null) {
                Files.createDirectories(outPath.getParent());
            }
            Files.write(outPath, records, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Saved " + records.size() + " records to " + outPath.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }
}
