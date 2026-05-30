/**
 * Exercise 16: Palindrome Checker
 * Objective: Combine string manipulation and conditional logic.
 * 
 * Checks if a string is a palindrome.
 */
import java.util.Scanner;

public class PalindromeChecker {
    
    public static boolean isPalindrome(String str) {
        // Remove non-alphanumeric characters and convert to lowercase
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        // Check if string reads the same forwards and backwards
        String reversed = new StringBuilder(cleaned).reverse().toString();
        
        return cleaned.equals(reversed);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Palindrome Checker ===");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(cleaned).reverse().toString();
        
        System.out.println("\nOriginal: " + input);
        System.out.println("After cleaning: " + cleaned);
        System.out.println("Reversed: " + reversed);
        
        if (isPalindrome(input)) {
            System.out.println("\n✓ '" + input + "' is a PALINDROME!");
        } else {
            System.out.println("\n✗ '" + input + "' is NOT a palindrome.");
        }
        
        // Show some examples
        System.out.println("\n=== Palindrome Examples ===");
        String[] examples = {
            "racecar",
            "A man, a plan, a canal: Panama",
            "Was it a car or a cat I saw?",
            "Madam",
            "hello",
            "12321",
            "No lemon, no melon"
        };
        
        for (String example : examples) {
            boolean isPalin = isPalindrome(example);
            String status = isPalin ? "✓ Palindrome" : "✗ Not a palindrome";
            System.out.println(example + " => " + status);
        }
        
        scanner.close();
    }
}
