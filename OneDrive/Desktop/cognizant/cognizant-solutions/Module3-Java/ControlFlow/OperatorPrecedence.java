/**
 * Exercise 8: Operator Precedence
 * Objective: Explore how Java evaluates expressions.
 * 
 * Demonstrates operator precedence and order of operations in Java.
 */
public class OperatorPrecedence {
    public static void main(String[] args) {
        System.out.println("=== Operator Precedence Examples ===\n");
        
        // Example 1: Multiplication before addition
        int result1 = 10 + 5 * 2;
        System.out.println("Expression: 10 + 5 * 2");
        System.out.println("Evaluation: 10 + (5 * 2) = 10 + 10 = " + result1);
        System.out.println("(Multiplication has higher precedence than addition)\n");
        
        // Example 2: Using parentheses to change order
        int result2 = (10 + 5) * 2;
        System.out.println("Expression: (10 + 5) * 2");
        System.out.println("Evaluation: (15) * 2 = " + result2);
        System.out.println("(Parentheses have highest precedence)\n");
        
        // Example 3: Division and multiplication (same precedence, left-to-right)
        int result3 = 20 / 4 * 5;
        System.out.println("Expression: 20 / 4 * 5");
        System.out.println("Evaluation: (20 / 4) * 5 = 5 * 5 = " + result3);
        System.out.println("(Same precedence operators are evaluated left to right)\n");
        
        // Example 4: Complex expression
        int result4 = 2 + 3 * 4 - 5 / 2;
        System.out.println("Expression: 2 + 3 * 4 - 5 / 2");
        System.out.println("Step 1: 3 * 4 = 12, 5 / 2 = 2 (integer division)");
        System.out.println("Step 2: 2 + 12 - 2 = 12");
        System.out.println("Result: " + result4 + "\n");
        
        // Example 5: Comparison and logical operators
        boolean result5 = 5 > 3 && 2 < 4 || 1 == 2;
        System.out.println("Expression: 5 > 3 && 2 < 4 || 1 == 2");
        System.out.println("Evaluation: true && true || false");
        System.out.println("Evaluation: true || false = " + result5);
        System.out.println("(Logical AND has higher precedence than logical OR)\n");
        
        // Precedence summary
        System.out.println("=== Operator Precedence (Highest to Lowest) ===");
        System.out.println("1. Parentheses ()");
        System.out.println("2. Multiplication *, Division /, Modulus %");
        System.out.println("3. Addition +, Subtraction -");
        System.out.println("4. Relational <, >, <=, >=");
        System.out.println("5. Equality ==, !=");
        System.out.println("6. Logical AND &&");
        System.out.println("7. Logical OR ||");
        System.out.println("8. Assignment =, +=, -=, etc.");
    }
}
