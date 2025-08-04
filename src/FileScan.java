import javax.swing.JFileChooser;
import java.io.*;

public class FileScan {

    public static void main(String[] args) {
        File file;

        if (args.length == 1) {
            file = new File(args[0]);
            if (!file.exists() || !file.isFile()) {
                System.err.println("Error: File not found: " + args[0]);
                System.exit(1);
            }
        }
        else {
            JFileChooser chooser = new JFileChooser(new File("src"));
            chooser.setDialogTitle("Select a text file to scan");
            int choice = chooser.showOpenDialog(null);
            if (choice != JFileChooser.APPROVE_OPTION) {
                System.out.println("No file selected. Exiting.");
                return;
            }
            file = chooser.getSelectedFile();
        }

        int lines = 0, words = 0, chars = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines++;
                chars += line.length() + System.lineSeparator().length();
                String[] ws = line.trim().isEmpty()
                        ? new String[0]
                        : line.trim().split("\\s+");
                words += ws.length;
            }
        }
        catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(2);
        }

        System.out.println("Scanning:   " + file.getName());
        System.out.printf("Lines:      %d%nWords:      %d%nChars:      %d%n",
                lines, words, chars);
    }
}