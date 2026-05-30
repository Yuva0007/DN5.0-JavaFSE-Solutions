/**
 * Exercise 37: Using javap to Inspect Bytecode
 * Objective: Explore compiled .class files.
 * 
 * This exercise demonstrates how to use javap to inspect bytecode.
 * 
 * Steps to run:
 * 1. Compile this file: javac JavapInspect.java
 * 2. Inspect bytecode: javap -c JavapInspect
 * 3. Get verbose output: javap -v JavapInspect
 * 4. List methods only: javap -public JavapInspect
 */
public class JavapInspect {
    
    // Simple method
    public int add(int a, int b) {
        return a + b;
    }
    
    // Method with loop
    public int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    // Method with condition
    public String checkNumber(int num) {
        if (num > 0) {
            return "Positive";
        } else if (num < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }
    
    // Main method for demonstration
    public static void main(String[] args) {
        System.out.println("=== Bytecode Inspection with javap ===\n");
        System.out.println("This class demonstrates bytecode inspection.");
        System.out.println("");
        System.out.println("To inspect bytecode, run these commands:");
        System.out.println("1. Compile: javac JavapInspect.java");
        System.out.println("2. View bytecode: javap -c JavapInspect");
        System.out.println("3. View detailed info: javap -private -v JavapInspect");
        System.out.println("4. View method signatures: javap -public JavapInspect");
        System.out.println("");
        System.out.println("The bytecode output will show:");
        System.out.println("- Method names and signatures");
        System.out.println("- Local variable tables");
        System.out.println("- Stack depth information");
        System.out.println("- JVM instructions (bytecode)");
        System.out.println("- Line number information");
        
        // Example usage
        JavapInspect inspector = new JavapInspect();
        System.out.println("\nExample results:");
        System.out.println("add(5, 3) = " + inspector.add(5, 3));
        System.out.println("factorial(5) = " + inspector.factorial(5));
        System.out.println("checkNumber(10) = " + inspector.checkNumber(10));
    }
}
