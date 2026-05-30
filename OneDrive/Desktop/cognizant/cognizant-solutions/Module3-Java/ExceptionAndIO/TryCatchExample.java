/**
 * Exercise 20: Try-Catch Example
 * Objective: Handle exceptions gracefully.
 * 
 * Handles division by zero using try-catch.
 */
import java.util.Scanner;

public class TryCatchExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Division Calculator with Exception Handling ===\n");
        
        try {
            System.out.print("Enter the first integer: ");
            int num1 = scanner.nextInt();
            
            System.out.print("Enter the second integer: ");
            int num2 = scanner.nextInt();
            
            // This may throw ArithmeticException if num2 is 0
            int result = num1 / num2;
            
            System.out.println("\nResult of " + num1 + " / " + num2 + " = " + result);
            
        } catch (ArithmeticException e) {
            System.out.println("\n✗ Error: Cannot divide by zero!");
            System.out.println("Exception message: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n✗ Error: Invalid input!");
            System.out.println("Please enter valid integers.");
        } finally {
            System.out.println("\nProgram execution completed.");
            scanner.close();
        }
    }
}
