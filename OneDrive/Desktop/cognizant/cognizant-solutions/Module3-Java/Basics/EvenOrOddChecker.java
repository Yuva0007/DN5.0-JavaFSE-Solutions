/**
 * Exercise 3: Even or Odd Checker
 * Objective: Utilize conditional statements.
 * 
 * Determines if a number entered by the user is even or odd
 * using the modulus operator.
 */
import java.util.Scanner;

public class EvenOrOddChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }
        
        scanner.close();
    }
}
