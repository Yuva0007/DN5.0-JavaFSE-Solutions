/**
 * Exercise 21: Custom Exception
 * Objective: Create and use custom exceptions.
 * 
 * Demonstrates defining and throwing a custom exception.
 */
import java.util.Scanner;

// Define custom exception
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class CustomException {
    
    // Method that validates age
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Age cannot be negative!");
        }
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18 years old. You are " + age + " years old.");
        }
        if (age > 150) {
            throw new InvalidAgeException("Age is unrealistic! Maximum age: 150");
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Custom Exception Example ===\n");
        
        boolean validInput = false;
        
        while (!validInput) {
            try {
                System.out.print("Enter your age: ");
                int age = scanner.nextInt();
                
                // Validate age - this may throw InvalidAgeException
                validateAge(age);
                
                System.out.println("✓ Age is valid! You are " + age + " years old.");
                System.out.println("You are eligible for the service.");
                validInput = true;
                
            } catch (InvalidAgeException e) {
                System.out.println("✗ Error: " + e.getMessage());
                System.out.println("Please try again.\n");
            } catch (Exception e) {
                System.out.println("✗ Invalid input! Please enter a valid integer.\n");
                scanner.nextLine(); // Clear invalid input
            }
        }
        
        scanner.close();
    }
}
