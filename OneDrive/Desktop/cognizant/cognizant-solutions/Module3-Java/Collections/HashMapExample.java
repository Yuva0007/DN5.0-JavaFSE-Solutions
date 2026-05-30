/**
 * Exercise 25: HashMap Example
 * Objective: Use key-value pairs.
 * 
 * Maps student IDs to names using HashMap.
 */
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

public class HashMapExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create a HashMap with Integer keys and String values
        HashMap<Integer, String> students = new HashMap<>();
        
        // Add some initial data
        students.put(101, "Alice Johnson");
        students.put(102, "Bob Smith");
        students.put(103, "Charlie Brown");
        
        System.out.println("=== Student ID to Name Mapper ===");
        int choice = 0;
        
        while (true) {
            System.out.println("\n1. Add student");
            System.out.println("2. Retrieve student by ID");
            System.out.println("3. View all students");
            System.out.println("4. Remove student");
            System.out.println("5. Check if ID exists");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    students.put(id, name);
                    System.out.println("✓ Student added successfully!");
                    break;
                    
                case 2:
                    System.out.print("Enter student ID to retrieve: ");
                    int searchId = scanner.nextInt();
                    if (students.containsKey(searchId)) {
                        System.out.println("✓ ID " + searchId + ": " + students.get(searchId));
                    } else {
                        System.out.println("✗ Student ID not found!");
                    }
                    break;
                    
                case 3:
                    System.out.println("\n--- All Students ---");
                    if (students.isEmpty()) {
                        System.out.println("No students in the database.");
                    } else {
                        Set<Integer> keys = students.keySet();
                        for (Integer key : keys) {
                            System.out.println("ID " + key + ": " + students.get(key));
                        }
                    }
                    break;
                    
                case 4:
                    System.out.print("Enter student ID to remove: ");
                    int removeId = scanner.nextInt();
                    if (students.containsKey(removeId)) {
                        students.remove(removeId);
                        System.out.println("✓ Student removed successfully!");
                    } else {
                        System.out.println("✗ Student ID not found!");
                    }
                    break;
                    
                case 5:
                    System.out.print("Enter student ID to check: ");
                    int checkId = scanner.nextInt();
                    if (students.containsKey(checkId)) {
                        System.out.println("✓ ID " + checkId + " exists in the database.");
                    } else {
                        System.out.println("✗ ID " + checkId + " does not exist.");
                    }
                    break;
                    
                case 6:
                    System.out.println("Exiting... Total students: " + students.size());
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
