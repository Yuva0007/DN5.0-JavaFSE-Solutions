/**
 * Exercise 14: Array Sum and Average
 * Objective: Work with arrays and perform calculations.
 * 
 * Calculates the sum and average of array elements.
 */
import java.util.Scanner;

public class ArraySumAndAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        
        // Create array to store elements
        double[] numbers = new double[n];
        double sum = 0;
        
        // Read elements from user
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextDouble();
            sum += numbers[i];
        }
        
        // Calculate average
        double average = sum / n;
        
        // Display results
        System.out.println("\n=== Results ===");
        System.out.println("Array Elements:");
        for (double num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        
        // Find min and max
        double min = numbers[0];
        double max = numbers[0];
        for (double num : numbers) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        
        scanner.close();
    }
}
