/**
 * Exercise 22: File Writing
 * Objective: Write data to a file.
 * 
 * Writes user input to a text file named output.txt.
 */
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWriting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileWriter writer = null;
        
        try {
            System.out.println("=== File Writing Example ===\n");
            
            // Create a FileWriter object
            writer = new FileWriter("output.txt");
            
            System.out.println("File 'output.txt' is ready for writing.");
            System.out.println("Enter lines of text (type 'done' to finish):\n");
            
            String line;
            int lineCount = 0;
            
            while (true) {
                System.out.print("Line " + (lineCount + 1) + ": ");
                line = scanner.nextLine();
                
                if (line.equalsIgnoreCase("done")) {
                    break;
                }
                
                // Write to file
                writer.write(line + "\n");
                lineCount++;
            }
            
            System.out.println("\n✓ Successfully wrote " + lineCount + " lines to output.txt");
            System.out.println("File location: " + System.getProperty("user.dir") + "\\output.txt");
            
        } catch (IOException e) {
            System.out.println("✗ Error writing to file: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                    System.out.println("✓ File closed successfully.");
                } catch (IOException e) {
                    System.out.println("✗ Error closing file: " + e.getMessage());
                }
            }
            scanner.close();
        }
    }
}
