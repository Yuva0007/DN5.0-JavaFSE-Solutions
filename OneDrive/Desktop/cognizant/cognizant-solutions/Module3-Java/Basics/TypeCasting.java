/**
 * Exercise 7: Type Casting Example
 * Objective: Practice type casting between different data types.
 * 
 * Demonstrates implicit and explicit type casting.
 */
public class TypeCasting {
    public static void main(String[] args) {
        System.out.println("=== Type Casting Examples ===\n");
        
        // Explicit casting: Double to Integer
        System.out.println("--- Explicit Casting (Double to Integer) ---");
        double doubleValue = 9.99;
        int intValue = (int) doubleValue;
        System.out.println("Original double value: " + doubleValue);
        System.out.println("Cast to int: " + intValue);
        System.out.println("(Note: Decimal part is truncated)\n");
        
        // Implicit casting: Integer to Double (Widening)
        System.out.println("--- Implicit Casting (Integer to Double - Widening) ---");
        int intValue2 = 42;
        double doubleValue2 = intValue2;
        System.out.println("Original int value: " + intValue2);
        System.out.println("Implicitly cast to double: " + doubleValue2);
        System.out.println("(No data loss in widening conversion)\n");
        
        // Narrowing: Long to Integer
        System.out.println("--- Narrowing Casting (Long to Integer) ---");
        long longValue = 100000L;
        int intValue3 = (int) longValue;
        System.out.println("Original long value: " + longValue);
        System.out.println("Cast to int: " + intValue3 + "\n");
        
        // Integer to Byte (Narrowing with loss)
        System.out.println("--- Narrowing Casting (Integer to Byte) ---");
        int intValue4 = 200;
        byte byteValue = (byte) intValue4;
        System.out.println("Original int value: " + intValue4);
        System.out.println("Cast to byte: " + byteValue);
        System.out.println("(Byte range is -128 to 127, so overflow occurs)\n");
        
        // String to numeric types (using wrapper classes)
        System.out.println("--- String to Numeric Conversion ---");
        String stringNum = "123";
        int intFromString = Integer.parseInt(stringNum);
        double doubleFromString = Double.parseDouble("45.67");
        System.out.println("String \"" + stringNum + "\" parsed to int: " + intFromString);
        System.out.println("String \"45.67\" parsed to double: " + doubleFromString);
    }
}
