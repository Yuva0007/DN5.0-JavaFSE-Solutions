/**
 * Exercise 11: Factorial Calculator
 * Objective: Use loops to perform repetitive calculations.
 * 
 * Calculates the factorial of a number entered by the user.
 * Factorial of n (n!) = n × (n-1) × (n-2) × ... × 1
 */
import java.util.Scanner;

public class FactorialCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();
        
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers!");
        } else if (number == 0 || number == 1) {
            System.out.println("Factorial of " + number + " is: 1");
        } else {
            long factorial = 1;
            
            for (int i = 2; i <= number; i++) {
                factorial *= i;
            }
            
            System.out.println("Factorial of " + number + " is: " + factorial);
            
            // Display the calculation
            System.out.print("\nCalculation: ");
            for (int i = number; i >= 1; i--) {
                if (i == 1) {
                    System.out.print(i);
                } else {
                    System.out.print(i + " × ");
                }
            }
            System.out.println(" = " + factorial);
        }
        
        scanner.close();
    }
}
