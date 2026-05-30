/**
 * Exercise 26: Thread Creation
 * Objective: Implement multithreading.
 * 
 * Creates and runs two threads that print messages.
 */

// Method 1: Extend Thread class
class MyThread extends Thread {
    private String name;
    
    public MyThread(String name) {
        this.name = name;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " - Count: " + i);
            try {
                Thread.sleep(500); // Sleep for 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println(name + " was interrupted.");
            }
        }
        System.out.println(name + " finished execution.");
    }
}

// Method 2: Implement Runnable interface
class MyRunnable implements Runnable {
    private String name;
    
    public MyRunnable(String name) {
        this.name = name;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " - Message: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(name + " was interrupted.");
            }
        }
        System.out.println(name + " finished execution.");
    }
}

public class ThreadCreation {
    public static void main(String[] args) {
        System.out.println("=== Thread Creation Example ===\n");
        
        // Method 1: Using Thread class
        System.out.println("--- Method 1: Extending Thread Class ---");
        MyThread thread1 = new MyThread("Thread-1");
        MyThread thread2 = new MyThread("Thread-2");
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join(); // Wait for thread1 to finish
            thread2.join(); // Wait for thread2 to finish
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }
        
        System.out.println("\n--- Method 2: Implementing Runnable ---");
        Thread thread3 = new Thread(new MyRunnable("Thread-3"));
        Thread thread4 = new Thread(new MyRunnable("Thread-4"));
        
        thread3.start();
        thread4.start();
        
        try {
            thread3.join();
            thread4.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }
        
        System.out.println("\n✓ All threads have completed execution.");
        System.out.println("\nNote: When you run this, you may see interleaved output");
        System.out.println("because threads execute concurrently on the same CPU.");
    }
}
