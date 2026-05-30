/**
 * Exercise 5: Multiplication Table
 * Objective: Implement loops.
 * 
 * Prints the multiplication table for a number up to 10.
 */
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number to generate its multiplication table: ");
        int number = scanner.nextInt();
        
        System.out.println("\n=== Multiplication Table of " + number + " ===");
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        
        scanner.close();
    }
}
