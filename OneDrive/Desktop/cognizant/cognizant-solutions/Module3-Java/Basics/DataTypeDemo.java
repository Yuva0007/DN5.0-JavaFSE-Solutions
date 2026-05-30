/**
 * Exercise 6: Data Type Demonstration
 * Objective: Understand Java's primitive data types.
 * 
 * Demonstrates declaring and displaying different primitive data types.
 */
public class DataTypeDemo {
    public static void main(String[] args) {
        // Integer types
        byte byteVar = 127;
        short shortVar = 32000;
        int intVar = 2147483647;
        long longVar = 9223372036854775807L;
        
        // Floating point types
        float floatVar = 3.14f;
        double doubleVar = 3.141592653589793;
        
        // Character type
        char charVar = 'A';
        
        // Boolean type
        boolean booleanVar = true;
        
        // String (reference type)
        String stringVar = "Java";
        
        System.out.println("=== Java Primitive Data Types ===");
        System.out.println("byte: " + byteVar + " (range: -128 to 127)");
        System.out.println("short: " + shortVar + " (range: -32,768 to 32,767)");
        System.out.println("int: " + intVar + " (range: -2^31 to 2^31-1)");
        System.out.println("long: " + longVar + " (range: -2^63 to 2^63-1)");
        System.out.println("float: " + floatVar + " (6-7 decimal digits)");
        System.out.println("double: " + doubleVar + " (15-16 decimal digits)");
        System.out.println("char: " + charVar + " (single Unicode character)");
        System.out.println("boolean: " + booleanVar + " (true or false)");
        System.out.println("String: " + stringVar + " (reference type)");
    }
}
