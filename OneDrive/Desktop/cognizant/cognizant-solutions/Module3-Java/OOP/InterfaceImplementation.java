/**
 * Exercise 19: Interface Implementation
 * Objective: Use interfaces in Java.
 * 
 * Demonstrates implementing an interface with multiple classes.
 */

// Define the Playable interface
interface Playable {
    void play();
    void stop();
    String getInstrumentName();
}

// Implement interface in Guitar class
class Guitar implements Playable {
    private String name;
    private boolean isPlaying;
    
    public Guitar(String name) {
        this.name = name;
        this.isPlaying = false;
    }
    
    @Override
    public void play() {
        isPlaying = true;
        System.out.println("🎸 " + name + " is playing beautiful guitar melodies!");
        System.out.println("   Ding ding ding... *strums strings*");
    }
    
    @Override
    public void stop() {
        isPlaying = false;
        System.out.println("🎸 " + name + " stopped playing.");
    }
    
    @Override
    public String getInstrumentName() {
        return name;
    }
    
    public boolean isPlaying() {
        return isPlaying;
    }
}

// Implement interface in Piano class
class Piano implements Playable {
    private String name;
    private boolean isPlaying;
    
    public Piano(String name) {
        this.name = name;
        this.isPlaying = false;
    }
    
    @Override
    public void play() {
        isPlaying = true;
        System.out.println("🎹 " + name + " is playing classical piano music!");
        System.out.println("   Do Re Mi Fa... *piano keys pressed*");
    }
    
    @Override
    public void stop() {
        isPlaying = false;
        System.out.println("🎹 " + name + " stopped playing.");
    }
    
    @Override
    public String getInstrumentName() {
        return name;
    }
    
    public boolean isPlaying() {
        return isPlaying;
    }
}

// Implement interface in Violin class
class Violin implements Playable {
    private String name;
    private boolean isPlaying;
    
    public Violin(String name) {
        this.name = name;
        this.isPlaying = false;
    }
    
    @Override
    public void play() {
        isPlaying = true;
        System.out.println("🎻 " + name + " is playing sweet violin music!");
        System.out.println("   Screeech... *bow moves across strings*");
    }
    
    @Override
    public void stop() {
        isPlaying = false;
        System.out.println("🎻 " + name + " stopped playing.");
    }
    
    @Override
    public String getInstrumentName() {
        return name;
    }
    
    public boolean isPlaying() {
        return isPlaying;
    }
}

// Main class
public class InterfaceImplementation {
    public static void main(String[] args) {
        System.out.println("=== Interface Implementation ===\n");
        
        // Create instances of different instruments
        Guitar guitar = new Guitar("Acoustic Guitar");
        Piano piano = new Piano("Grand Piano");
        Violin violin = new Violin("Stradivarius Violin");
        
        // Create array of Playable references
        Playable[] instruments = {guitar, piano, violin};
        
        System.out.println("--- Playing Instruments ---\n");
        
        for (Playable instrument : instruments) {
            System.out.println("Instrument: " + instrument.getInstrumentName());
            instrument.play();
            System.out.println();
        }
        
        System.out.println("--- Stopping Instruments ---\n");
        
        for (Playable instrument : instruments) {
            instrument.stop();
            System.out.println();
        }
        
        System.out.println("=== Key Points ===");
        System.out.println("1. Playable is an interface that defines a contract.");
        System.out.println("2. Guitar, Piano, and Violin implement the Playable interface.");
        System.out.println("3. Each class provides its own implementation of play() and stop().");
        System.out.println("4. We can store different instrument objects in a Playable array.");
        System.out.println("5. This demonstrates polymorphism through interfaces.");
    }
}
