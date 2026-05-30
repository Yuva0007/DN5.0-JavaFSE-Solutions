/**
 * Exercise 28: Stream API
 * Objective: Process collections using streams.
 * 
 * Filters and displays even numbers from a list using Stream API.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPI {
    public static void main(String[] args) {
        System.out.println("=== Stream API Example ===\n");
        
        // Create a list of integers
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            numbers.add(i);
        }
        
        System.out.println("Original List: " + numbers);
        
        // Filter even numbers using Stream API
        System.out.println("\n--- Filter Even Numbers ---");
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even Numbers: " + evenNumbers);
        
        // Filter odd numbers
        System.out.println("\n--- Filter Odd Numbers ---");
        List<Integer> oddNumbers = numbers.stream()
            .filter(n -> n % 2 != 0)
            .collect(Collectors.toList());
        System.out.println("Odd Numbers: " + oddNumbers);
        
        // Map: Double each number
        System.out.println("\n--- Map: Double Each Number ---");
        List<Integer> doubled = numbers.stream()
            .map(n -> n * 2)
            .collect(Collectors.toList());
        System.out.println("Doubled Numbers: " + doubled);
        
        // Filter and Map: Get squares of even numbers
        System.out.println("\n--- Filter and Map: Squares of Even Numbers ---");
        List<Integer> squaredEvens = numbers.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squared Even Numbers: " + squaredEvens);
        
        // Count even numbers
        System.out.println("\n--- Count ---");
        long evenCount = numbers.stream()
            .filter(n -> n % 2 == 0)
            .count();
        System.out.println("Count of even numbers: " + evenCount);
        
        // Sum of even numbers
        System.out.println("\n--- Sum ---");
        int sumEven = numbers.stream()
            .filter(n -> n % 2 == 0)
            .reduce(0, (a, b) -> a + b);
        System.out.println("Sum of even numbers: " + sumEven);
        
        // Find first even number
        System.out.println("\n--- Find First ---");
        int firstEven = numbers.stream()
            .filter(n -> n % 2 == 0)
            .findFirst()
            .orElse(-1);
        System.out.println("First even number: " + firstEven);
        
        // Print each even number using forEach
        System.out.println("\n--- ForEach: Print Even Numbers ---");
        numbers.stream()
            .filter(n -> n % 2 == 0)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // Complex operation: filter, map, then print
        System.out.println("\n--- Complex Operation: Numbers > 10 and Double Them ---");
        numbers.stream()
            .filter(n -> n > 10)
            .map(n -> n * 2)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // String stream example
        System.out.println("\n--- String Stream Example ---");
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");
        fruits.add("Elderberry");
        
        List<String> longFruits = fruits.stream()
            .filter(fruit -> fruit.length() > 5)
            .collect(Collectors.toList());
        System.out.println("Fruits with more than 5 characters: " + longFruits);
        
        System.out.println("\n=== Stream API Operations ===");
        System.out.println("Intermediate Operations: filter(), map(), distinct(), sorted()");
        System.out.println("Terminal Operations: collect(), forEach(), count(), reduce(), findFirst()");
        System.out.println("Streams are lazy - intermediate operations don't execute until a terminal operation is called.");
    }
}
