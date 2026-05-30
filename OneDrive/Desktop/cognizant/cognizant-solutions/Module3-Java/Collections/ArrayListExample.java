/**
 * Exercise 24: ArrayList Example
 * Objective: Use dynamic arrays.
 * 
 * Manages a list of student names using ArrayList.
 */
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create an ArrayList to store student names
        ArrayList<String> students = new ArrayList<>();
        
        System.out.println("=== Student Name Manager ===");
        int choice = 0;
        
        while (true) {
            System.out.println("\n1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Remove student");
            System.out.println("4. Search student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    if (students.add(name)) {
                        System.out.println("✓ Student added successfully!");
                    }
                    break;
                    
                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students in the list.");
                    } else {
                        System.out.println("\n--- Student List ---");
                        for (int i = 0; i < students.size(); i++) {
                            System.out.println((i + 1) + ". " + students.get(i));
                        }
                    }
                    break;
                    
                case 3:
                    System.out.print("Enter student name to remove: ");
                    String removeStudent = scanner.nextLine();
                    if (students.remove(removeStudent)) {
                        System.out.println("✓ Student removed successfully!");
                    } else {
                        System.out.println("✗ Student not found!");
                    }
                    break;
                    
                case 4:
                    System.out.print("Enter student name to search: ");
                    String searchStudent = scanner.nextLine();
                    if (students.contains(searchStudent)) {
                        int index = students.indexOf(searchStudent);
                        System.out.println("✓ Found: " + searchStudent + " at position " + (index + 1));
                    } else {
                        System.out.println("✗ Student not found!");
                    }
                    break;
                    
                case 5:
                    System.out.println("Exiting... Total students: " + students.size());
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
