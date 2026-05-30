/**
 * Exercise 9: Grade Calculator
 * Objective: Use conditional statements to determine grades.
 * 
 * Assigns grades based on marks entered by the user.
 */
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter marks (0-100): ");
        int marks = scanner.nextInt();
        
        // Validate input
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Marks should be between 0 and 100.");
            scanner.close();
            return;
        }
        
        String grade;
        
        if (marks >= 90) {
            grade = "A";
        } else if (marks >= 80) {
            grade = "B";
        } else if (marks >= 70) {
            grade = "C";
        } else if (marks >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }
        
        System.out.println("\nMarks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("\nGrade Scale:");
        System.out.println("90-100: A (Excellent)");
        System.out.println("80-89:  B (Good)");
        System.out.println("70-79:  C (Average)");
        System.out.println("60-69:  D (Below Average)");
        System.out.println("Below 60: F (Fail)");
        
        scanner.close();
    }
}
