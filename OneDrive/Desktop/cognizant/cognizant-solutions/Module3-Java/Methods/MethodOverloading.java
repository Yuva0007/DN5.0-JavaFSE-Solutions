/**
 * Exercise 12: Method Overloading
 * Objective: Understand method overloading in Java.
 * 
 * Demonstrates method overloading by creating multiple methods
 * with the same name but different parameters.
 */
public class MethodOverloading {
    
    // Method 1: Add two integers
    public static int add(int a, int b) {
        System.out.println("Calling add(int, int)");
        return a + b;
    }
    
    // Method 2: Add two doubles
    public static double add(double a, double b) {
        System.out.println("Calling add(double, double)");
        return a + b;
    }
    
    // Method 3: Add three integers
    public static int add(int a, int b, int c) {
        System.out.println("Calling add(int, int, int)");
        return a + b + c;
    }
    
    // Method 4: Add two integers and one double
    public static double add(int a, int b, double c) {
        System.out.println("Calling add(int, int, double)");
        return a + b + c;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Method Overloading Example ===\n");
        
        // Call add with two integers
        System.out.println("Result: " + add(10, 20));
        System.out.println();
        
        // Call add with two doubles
        System.out.println("Result: " + add(10.5, 20.5));
        System.out.println();
        
        // Call add with three integers
        System.out.println("Result: " + add(10, 20, 30));
        System.out.println();
        
        // Call add with two integers and one double
        System.out.println("Result: " + add(10, 20, 15.5));
        System.out.println();
        
        System.out.println("=== Summary ===");
        System.out.println("The same method name 'add' was used with different parameters.");
        System.out.println("Java determined which method to call based on the argument types and count.");
        System.out.println("This is called METHOD OVERLOADING.");
    }
}
