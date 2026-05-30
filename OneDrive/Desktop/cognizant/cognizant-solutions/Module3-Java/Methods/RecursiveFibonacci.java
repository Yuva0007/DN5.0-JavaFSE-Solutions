/**
 * Exercise 13: Recursive Fibonacci
 * Objective: Implement recursion.
 * 
 * Calculates the nth Fibonacci number using recursion.
 * Fibonacci sequence: 0, 1, 1, 2, 3, 5, 8, 13, 21, ...
 */
import java.util.Scanner;

public class RecursiveFibonacci {
    
    /**
     * Recursive method to calculate Fibonacci number
     * @param n the position in the Fibonacci sequence
     * @return the nth Fibonacci number
     */
    public static long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    /**
     * Optimized iterative approach for comparison
     */
    public static long fibonacciIterative(int n) {
        if (n <= 1) {
            return n;
        }
        
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Recursive Fibonacci Calculator ===");
        System.out.print("Enter a positive integer n: ");
        int n = scanner.nextInt();
        
        if (n < 0) {
            System.out.println("Please enter a non-negative integer!");
        } else {
            // Recursive approach
            System.out.println("\nRecursive Approach:");
            long recursiveResult = fibonacci(n);
            System.out.println("The " + n + "th Fibonacci number is: " + recursiveResult);
            
            // Iterative approach for comparison
            System.out.println("\nIterative Approach:");
            long iterativeResult = fibonacciIterative(n);
            System.out.println("The " + n + "th Fibonacci number is: " + iterativeResult);
            
            // Display first 10 Fibonacci numbers
            System.out.println("\nFirst 10 Fibonacci Numbers:");
            for (int i = 0; i < 10; i++) {
                System.out.print(fibonacci(i) + " ");
            }
            System.out.println();
            
            System.out.println("\nNote: For larger values of n (n > 35), recursion becomes very slow");
            System.out.println("due to repeated calculations. The iterative approach is more efficient.");
        }
        
        scanner.close();
    }
}
