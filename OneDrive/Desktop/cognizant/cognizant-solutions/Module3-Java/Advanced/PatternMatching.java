/**
 * Exercise 30: Pattern Matching for switch (Java 21)
 * Objective: Simplify conditional logic with pattern matching.
 * 
 * Determines the type of an object and responds accordingly.
 * Note: This requires Java 21+
 */
public class PatternMatching {
    
    // Method using switch expression with pattern matching
    public static String analyzeObject(Object obj) {
        return switch (obj) {
            case Integer i -> "Integer: " + i + ", value * 2 = " + (i * 2);
            case String s -> "String: \"" + s + "\", length = " + s.length();
            case Double d -> "Double: " + d + ", rounded = " + Math.round(d);
            case Boolean b -> "Boolean: " + b;
            case null -> "Null object";
            default -> "Unknown type: " + obj.getClass().getSimpleName();
        };
    }
    
    // Method for type-based processing
    public static void processValue(Object value) {
        switch (value) {
            case Integer i when i > 0:
                System.out.println("Positive integer: " + i);
                break;
            case Integer i when i < 0:
                System.out.println("Negative integer: " + i);
                break;
            case Integer i:
                System.out.println("Zero");
                break;
            case String s when s.length() > 10:
                System.out.println("Long string: " + s);
                break;
            case String s:
                System.out.println("Short string: " + s);
                break;
            case Double d:
                System.out.println("Double value: " + d);
                break;
            default:
                System.out.println("Other type: " + value.getClass().getSimpleName());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Pattern Matching for switch (Java 21) ===\n");
        
        // Test various objects
        Object[] testObjects = {
            42,
            "Hello",
            3.14,
            true,
            "This is a very long string that exceeds ten characters",
            -100,
            null
        };
        
        System.out.println("--- Using switch with return ---");
        for (Object obj : testObjects) {
            System.out.println(analyzeObject(obj));
        }
        
        System.out.println("\n--- Using switch with guards (pattern matching) ---");
        for (Object obj : testObjects) {
            if (obj != null) {
                processValue(obj);
            }
        }
        
        // Example with custom types
        System.out.println("\n--- Custom type handling ---");
        var result1 = analyzeObject(100);
        var result2 = analyzeObject("Pattern matching in Java");
        var result3 = analyzeObject(2.718);
        
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        
        System.out.println("\n=== Pattern Matching Benefits ===");
        System.out.println("1. More concise than if-else chains");
        System.out.println("2. Type safety at compile time");
        System.out.println("3. Guard conditions for complex logic");
        System.out.println("4. Automatic variable binding (e.g., case Integer i)");
        System.out.println("5. Improved readability and maintainability");
    }
}
