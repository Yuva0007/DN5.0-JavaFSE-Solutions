/**
 * Exercise 40: Virtual Threads (Java 21)
 * Objective: Use lightweight threads for scalable concurrency.
 * 
 * Launches 100,000 virtual threads that each print a message.
 * Requires Java 21+
 * 
 * Run with: java --enable-preview VirtualThreads
 */
public class VirtualThreads {
    
    static class Task implements Runnable {
        private int taskId;
        
        public Task(int taskId) {
            this.taskId = taskId;
        }
        
        @Override
        public void run() {
            // Simulate some work
            try {
                Thread.sleep(100); // Sleep for 100ms
                System.out.println("Task " + taskId + " completed");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Virtual Threads Example (Java 21) ===\n");
        
        // Test 1: Small number of virtual threads
        System.out.println("--- Test 1: 10 Virtual Threads ---");
        long startTime = System.currentTimeMillis();
        
        for (int i = 1; i <= 10; i++) {
            Thread vt = Thread.ofVirtual()
                .name("VirtualThread-" + i)
                .start(new Task(i));
        }
        
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken: " + (endTime - startTime) + "ms\n");
        
        // Test 2: Large number of virtual threads (100,000)
        System.out.println("--- Test 2: 100,000 Virtual Threads ---");
        startTime = System.currentTimeMillis();
        
        Thread[] virtualThreads = new Thread[100000];
        for (int i = 0; i < 100000; i++) {
            final int id = i;
            virtualThreads[i] = Thread.ofVirtual()
                .start(() -> {
                    try {
                        Thread.sleep(50); // 50ms sleep
                        if (id % 10000 == 0) {
                            System.out.println("Progress: Task " + id + " completed");
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
        }
        
        // Wait for all virtual threads to complete
        for (Thread vt : virtualThreads) {
            try {
                vt.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        endTime = System.currentTimeMillis();
        System.out.println("\n✓ All 100,000 virtual threads completed!");
        System.out.println("Total time taken: " + (endTime - startTime) + "ms");
        System.out.println("Memory efficient: Virtual threads use ~1 KB each vs ~1 MB for platform threads");
        
        // Test 3: Comparison with traditional threads
        System.out.println("\n--- Performance Comparison ---");
        System.out.println("Virtual Threads:");
        System.out.println("  - Lightweight (1 KB per thread)");
        System.out.println("  - Can launch millions in a single JVM");
        System.out.println("  - Managed by the JVM scheduler");
        System.out.println("  - Perfect for I/O-bound workloads");
        System.out.println("\nPlatform Threads (Traditional):");
        System.out.println("  - Heavyweight (1 MB per thread)");
        System.out.println("  - Limited by OS resources");
        System.out.println("  - Managed by OS scheduler");
        System.out.println("  - Better for CPU-bound workloads");
        
        System.out.println("\n=== Virtual Threads Benefits (Java 21+) ===");
        System.out.println("1. Massive scalability - millions of threads");
        System.out.println("2. Reduced memory footprint");
        System.out.println("3. Simplified concurrent programming");
        System.out.println("4. Better utilization of CPU cores");
        System.out.println("5. Compatible with existing Java code");
    }
}
