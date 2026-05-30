/**
 * Exercise 29: Records
 * Objective: Use the record keyword for immutable data structures (Java 16+).
 * 
 * Creates a record to represent a Person with name and age.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Define a record for Person
record Person(String name, int age) {
    // Compact constructor for validation
    public Person {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Age must be between 0 and 150");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
    }
    
    // Custom method
    public String getAgeGroup() {
        if (age < 18) return "Minor";
        if (age < 65) return "Adult";
        return "Senior";
    }
}

public class Records {
    public static void main(String[] args) {
        System.out.println("=== Records Example (Java 16+) ===\n");
        
        // Create Person records
        Person person1 = new Person("Alice", 28);
        Person person2 = new Person("Bob", 35);
        Person person3 = new Person("Charlie", 16);
        Person person4 = new Person("Diana", 72);
        Person person5 = new Person("Eve", 42);
        
        // Display individual persons
        System.out.println("--- Individual Persons ---");
        System.out.println(person1);  // Records have automatic toString()
        System.out.println(person2);
        System.out.println(person3);
        System.out.println(person4);
        System.out.println(person5);
        
        // Add to list
        List<Person> people = new ArrayList<>();
        people.add(person1);
        people.add(person2);
        people.add(person3);
        people.add(person4);
        people.add(person5);
        
        // Filter using Streams: Adults only (18-65)
        System.out.println("\n--- Adults (18-65 years) ---");
        List<Person> adults = people.stream()
            .filter(p -> p.age() >= 18 && p.age() < 65)
            .collect(Collectors.toList());
        adults.forEach(System.out::println);
        
        // Filter: Seniors only
        System.out.println("\n--- Seniors (65+ years) ---");
        List<Person> seniors = people.stream()
            .filter(p -> p.age() >= 65)
            .collect(Collectors.toList());
        seniors.forEach(System.out::println);
        
        // Map to names and filter
        System.out.println("\n--- People over 30 (names only) ---");
        List<String> namesOver30 = people.stream()
            .filter(p -> p.age() > 30)
            .map(Person::name)
            .collect(Collectors.toList());
        System.out.println(namesOver30);
        
        // Display age groups
        System.out.println("\n--- Age Groups ---");
        people.forEach(p -> System.out.println(p.name() + ": " + p.getAgeGroup()));
        
        // Record features demonstration
        System.out.println("\n--- Record Features ---");
        System.out.println("Accessor method for name: " + person1.name());
        System.out.println("Accessor method for age: " + person1.age());
        System.out.println("Automatic equals(): " + person1.equals(new Person("Alice", 28)));
        System.out.println("Automatic hashCode(): " + person1.hashCode());
        
        System.out.println("\n=== Benefits of Records ===");
        System.out.println("1. Immutable by default");
        System.out.println("2. Automatic toString(), equals(), hashCode()");
        System.out.println("3. Concise syntax for data classes");
        System.out.println("4. Validation in compact constructor");
    }
}
