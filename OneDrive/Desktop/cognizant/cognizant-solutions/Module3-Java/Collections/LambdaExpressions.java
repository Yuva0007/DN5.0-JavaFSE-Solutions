/**
 * Exercise 27: Lambda Expressions
 * Objective: Use functional programming features.
 * 
 * Sorts a list of strings using lambda expressions.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaExpressions {
    public static void main(String[] args) {
        System.out.println("=== Lambda Expressions ===\n");
        
        // Create a list of strings
        List<String> fruits = new ArrayList<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Kiwi");
        fruits.add("Cherry");
        
        System.out.println("Original List:");
        System.out.println(fruits);
        
        // Sort using lambda expression - Ascending order
        System.out.println("\n--- Sorted in Ascending Order ---");
        Collections.sort(fruits, (a, b) -> a.compareTo(b));
        System.out.println(fruits);
        
        // Sort using lambda expression - Descending order
        System.out.println("\n--- Sorted in Descending Order ---");
        Collections.sort(fruits, (a, b) -> b.compareTo(a));
        System.out.println(fruits);
        
        // Sort by length
        System.out.println("\n--- Sorted by Length ---");
        Collections.sort(fruits, (a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println(fruits);
        
        // Custom sorting: longer strings first
        System.out.println("\n--- Sorted by Length (Descending) ---");
        Collections.sort(fruits, (a, b) -> Integer.compare(b.length(), a.length()));
        System.out.println(fruits);
        
        // Using forEach with lambda
        System.out.println("\n--- Using forEach with Lambda ---");
        System.out.println("Fruits list:");
        fruits.forEach(fruit -> System.out.println("  - " + fruit));
        
        // Lambda with filter-like behavior using forEach
        System.out.println("\n--- Fruits starting with 'A' ---");
        fruits.forEach(fruit -> {
            if (fruit.startsWith("A")) {
                System.out.println("  - " + fruit);
            }
        });
        
        // Method reference example
        System.out.println("\n--- Using Method Reference ---");
        fruits.forEach(System.out::println);
        
        System.out.println("\n=== Lambda Expression Syntax ===");
        System.out.println("Single parameter: x -> x * 2");
        System.out.println("Multiple parameters: (a, b) -> a + b");
        System.out.println("No parameters: () -> \"Hello\"");
        System.out.println("Multiple statements: (a, b) -> { int c = a + b; return c; }");
    }
}
