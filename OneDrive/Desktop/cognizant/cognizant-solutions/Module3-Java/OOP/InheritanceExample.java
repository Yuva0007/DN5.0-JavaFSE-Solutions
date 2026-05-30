/**
 * Exercise 18: Inheritance Example
 * Objective: Implement inheritance.
 * 
 * Demonstrates inheritance with a base class Animal and subclass Dog.
 */

// Base class
class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void makeSound() {
        System.out.println(name + " makes some generic animal sound.");
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years");
    }
}

// Subclass 1
class Dog extends Animal {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age);  // Call parent constructor
        this.breed = breed;
    }
    
    // Override makeSound() method
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }
    
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Breed: " + breed);
    }
    
    public void fetch() {
        System.out.println(name + " is fetching the ball!");
    }
}

// Subclass 2
class Cat extends Animal {
    private String color;
    
    public Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }
    
    // Override makeSound() method
    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }
    
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Color: " + color);
    }
    
    public void scratch() {
        System.out.println(name + " is scratching the furniture!");
    }
}

// Main class
public class InheritanceExample {
    public static void main(String[] args) {
        System.out.println("=== Inheritance Example ===\n");
        
        // Create Animal object
        System.out.println("--- Animal ---");
        Animal animal = new Animal("Generic Animal", 5);
        animal.displayInfo();
        animal.makeSound();
        System.out.println();
        
        // Create Dog object
        System.out.println("--- Dog ---");
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        dog.displayInfo();
        dog.makeSound();
        dog.fetch();
        System.out.println();
        
        // Create Cat object
        System.out.println("--- Cat ---");
        Cat cat = new Cat("Whiskers", 2, "Orange");
        cat.displayInfo();
        cat.makeSound();
        cat.scratch();
        System.out.println();
        
        // Polymorphism demonstration
        System.out.println("--- Polymorphism Demonstration ---");
        Animal[] animals = {animal, dog, cat};
        for (Animal a : animals) {
            a.makeSound();
        }
    }
}
