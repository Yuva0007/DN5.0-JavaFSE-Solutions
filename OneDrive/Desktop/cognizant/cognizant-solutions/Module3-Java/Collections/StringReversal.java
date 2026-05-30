/**
 * Exercise 15: String Reversal
 * Objective: Manipulate strings.
 * 
 * Reverses a string using different methods.
 */
import java.util.Scanner;

public class StringReversal {
    
    // Method 1: Using a loop
    public static String reverseUsingLoop(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }
    
    // Method 2: Using StringBuilder
    public static String reverseUsingStringBuilder(String str) {
        return new StringBuilder(str).reverse().toString();
    }
    
    // Method 3: Using recursion
    public static String reverseUsingRecursion(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return reverseUsingRecursion(str.substring(1)) + str.charAt(0);
    }
    
    // Method 4: Using character array
    public static String reverseUsingCharArray(String str) {
        char[] chars = str.toCharArray();
        int left = 0, right = chars.length - 1;
        
        while (left < right) {
            // Swap
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            
            left++;
            right--;
        }
        
        return new String(chars);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== String Reversal ===");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        System.out.println("\n--- Method 1: Using Loop ---");
        String reversed1 = reverseUsingLoop(input);
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversed1);
        
        System.out.println("\n--- Method 2: Using StringBuilder ---");
        String reversed2 = reverseUsingStringBuilder(input);
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversed2);
        
        System.out.println("\n--- Method 3: Using Recursion ---");
        String reversed3 = reverseUsingRecursion(input);
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversed3);
        
        System.out.println("\n--- Method 4: Using Character Array ---");
        String reversed4 = reverseUsingCharArray(input);
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversed4);
        
        System.out.println("\n=== Performance Note ===");
        System.out.println("Method 2 (StringBuilder) is generally the most efficient.");
        System.out.println("Method 1 (Loop with concatenation) creates many intermediate strings.");
        System.out.println("Method 3 (Recursion) can cause stack overflow for very long strings.");
        
        scanner.close();
    }
}
