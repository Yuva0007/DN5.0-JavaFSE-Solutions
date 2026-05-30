/**
 * Exercise 17: Class and Object Creation
 * Objective: Understand classes and objects.
 * 
 * Demonstrates creating a Car class with attributes and methods.
 */

// Define the Car class
class Car {
    // Attributes
    private String make;
    private String model;
    private int year;
    
    // Constructor
    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    
    // Method to display car details
    public void displayDetails() {
        System.out.println("Car Details:");
        System.out.println("  Make: " + make);
        System.out.println("  Model: " + model);
        System.out.println("  Year: " + year);
        System.out.println();
    }
    
    // Getter methods
    public String getMake() {
        return make;
    }
    
    public String getModel() {
        return model;
    }
    
    public int getYear() {
        return year;
    }
    
    // Setter methods
    public void setMake(String make) {
        this.make = make;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    // Method to check if car is old
    public boolean isOld() {
        return year < 2010;
    }
}

// Main class to create and use Car objects
public class ClassAndObjectCreation {
    public static void main(String[] args) {
        System.out.println("=== Class and Object Creation ===\n");
        
        // Create first Car object
        Car car1 = new Car("Toyota", "Camry", 2020);
        car1.displayDetails();
        
        // Create second Car object
        Car car2 = new Car("Honda", "Civic", 2018);
        car2.displayDetails();
        
        // Create third Car object
        Car car3 = new Car("BMW", "X5", 2008);
        car3.displayDetails();
        
        // Use methods
        System.out.println("=== Status Check ===");
        System.out.println("Is car1 (Toyota Camry 2020) old? " + car1.isOld());
        System.out.println("Is car3 (BMW X5 2008) old? " + car3.isOld());
        System.out.println();
        
        // Modify car details using setters
        System.out.println("=== Updating car2 details ===");
        car2.setYear(2022);
        car2.displayDetails();
    }
}
