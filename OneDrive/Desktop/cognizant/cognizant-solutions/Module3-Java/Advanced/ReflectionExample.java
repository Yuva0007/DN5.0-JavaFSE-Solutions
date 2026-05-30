/**
 * Exercise 39: Reflection in Java
 * Objective: Use Java Reflection API.
 * 
 * Loads a class and invokes methods dynamically.
 */
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;

class Calculator {
    private int value;
    
    public Calculator(int initialValue) {
        this.value = initialValue;
    }
    
    public int add(int a, int b) {
        return a + b;
    }
    
    public int multiply(int a, int b) {
        return a * b;
    }
    
    public int getValue() {
        return value;
    }
    
    public void setValue(int newValue) {
        this.value = newValue;
    }
}

public class ReflectionExample {
    public static void main(String[] args) {
        System.out.println("=== Reflection API Example ===\n");
        
        try {
            // Load class dynamically using Class.forName()
            System.out.println("--- Loading Class Dynamically ---");
            Class<?> cls = Class.forName("Calculator");
            System.out.println("✓ Class loaded: " + cls.getName());
            
            // Get constructors
            System.out.println("\n--- Constructors ---");
            Constructor<?>[] constructors = cls.getDeclaredConstructors();
            for (Constructor<?> constructor : constructors) {
                System.out.println("Constructor: " + constructor);
            }
            
            // Get fields
            System.out.println("\n--- Fields ---");
            Field[] fields = cls.getDeclaredFields();
            for (Field field : fields) {
                System.out.println("Field: " + field.getType().getSimpleName() + " " + field.getName());
            }
            
            // Get methods
            System.out.println("\n--- Methods ---");
            Method[] methods = cls.getDeclaredMethods();
            for (Method method : methods) {
                System.out.print("Method: " + method.getName() + "(");
                Class<?>[] paramTypes = method.getParameterTypes();
                for (int i = 0; i < paramTypes.length; i++) {
                    System.out.print(paramTypes[i].getSimpleName());
                    if (i < paramTypes.length - 1) System.out.print(", ");
                }
                System.out.println(") -> " + method.getReturnType().getSimpleName());
            }
            
            // Create instance using reflection
            System.out.println("\n--- Creating Instance and Invoking Methods ---");
            Constructor<?> constructor = cls.getConstructor(int.class);
            Object instance = constructor.newInstance(100);
            System.out.println("✓ Instance created");
            
            // Invoke methods dynamically
            Method addMethod = cls.getMethod("add", int.class, int.class);
            Object result1 = addMethod.invoke(instance, 10, 20);
            System.out.println("add(10, 20) = " + result1);
            
            Method multiplyMethod = cls.getMethod("multiply", int.class, int.class);
            Object result2 = multiplyMethod.invoke(instance, 5, 6);
            System.out.println("multiply(5, 6) = " + result2);
            
            Method getValueMethod = cls.getMethod("getValue");
            Object result3 = getValueMethod.invoke(instance);
            System.out.println("getValue() = " + result3);
            
            // Invoke setter method
            Method setValueMethod = cls.getMethod("setValue", int.class);
            setValueMethod.invoke(instance, 200);
            System.out.println("setValue(200) invoked");
            
            Object result4 = getValueMethod.invoke(instance);
            System.out.println("getValue() after setValue = " + result4);
            
            System.out.println("\n✓ All reflection operations completed successfully!");
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
