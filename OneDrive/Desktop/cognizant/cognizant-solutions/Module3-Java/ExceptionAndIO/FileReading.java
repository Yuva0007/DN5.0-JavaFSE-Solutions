/**
 * Exercise 23: File Reading
 * Objective: Read data from a file.
 * 
 * Reads and displays the contents of output.txt.
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileReading {
    
    // Method 1: Using BufferedReader
    public static void readFileWithBufferedReader(String filename) {
        System.out.println("--- Method 1: Using BufferedReader ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 1;
            
            System.out.println("Contents of " + filename + ":\n");
            while ((line = reader.readLine()) != null) {
                System.out.println(lineNumber + ": " + line);
                lineNumber++;
            }
        } catch (IOException e) {
            System.out.println("✗ Error reading file: " + e.getMessage());
        }
    }
    
    // Method 2: Using Files.readAllLines (Java NIO)
    public static void readFileWithNIO(String filename) {
        System.out.println("\n--- Method 2: Using Files.readAllLines ---");
        try {
            System.out.println("Contents of " + filename + ":\n");
            Files.readAllLines(Paths.get(filename))
                .forEach(line -> System.out.println(line));
        } catch (IOException e) {
            System.out.println("✗ Error reading file: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== File Reading Example ===\n");
        
        String filename = "output.txt";
        
        // Check if file exists
        try {
            Files.readAllLines(Paths.get(filename));
        } catch (IOException e) {
            System.out.println("✗ File 'output.txt' not found!");
            System.out.println("Please run FileWriting.java first to create the file.");
            return;
        }
        
        // Read using both methods
        readFileWithBufferedReader(filename);
        readFileWithNIO(filename);
        
        // Get file information
        System.out.println("\n--- File Information ---");
        try {
            java.io.File file = new java.io.File(filename);
            System.out.println("File name: " + file.getName());
            System.out.println("File size: " + file.length() + " bytes");
            System.out.println("File path: " + file.getAbsolutePath());
            System.out.println("Last modified: " + new java.util.Date(file.lastModified()));
        } catch (Exception e) {
            System.out.println("✗ Error getting file information: " + e.getMessage());
        }
    }
}
