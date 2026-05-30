/**
 * Exercise 41: Executor Service and Callable
 * Objective: Use concurrency utilities.
 * 
 * Executes multiple Callable tasks that return results.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class FactorialCallable implements Callable<Integer> {
    private int number;
    
    public FactorialCallable(int number) {
        this.number = number;
    }
    
    @Override
    public Integer call() throws Exception {
        System.out.println("Computing factorial of " + number + " in thread: " + 
                          Thread.currentThread().getName());
        
        int result = 1;
        for (int i = 2; i <= number; i++) {
            result *= i;
            Thread.sleep(10); // Simulate work
        }
        
        return result;
    }
}

class SquareCallable implements Callable<Integer> {
    private int number;
    
    public SquareCallable(int number) {
        this.number = number;
    }
    
    @Override
    public Integer call() throws Exception {
        System.out.println("Computing square of " + number + " in thread: " + 
                          Thread.currentThread().getName());
        
        Thread.sleep(50); // Simulate work
        return number * number;
    }
}

class SumCallable implements Callable<Integer> {
    private int[] numbers;
    
    public SumCallable(int[] numbers) {
        this.numbers = numbers;
    }
    
    @Override
    public Integer call() throws Exception {
        System.out.println("Computing sum in thread: " + Thread.currentThread().getName());
        
        int sum = 0;
        for (int num : numbers) {
            sum += num;
            Thread.sleep(5); // Simulate work
        }
        
        return sum;
    }
}

public class ExecutorServiceExample {
    public static void main(String[] args) {
        System.out.println("=== Executor Service and Callable Example ===\n");
        
        // Create a thread pool with 3 threads
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        
        try {
            // Create list to hold Future objects
            List<Future<Integer>> futureList = new ArrayList<>();
            
            // Submit Callable tasks
            System.out.println("--- Submitting Tasks ---");
            
            futureList.add(executorService.submit(new FactorialCallable(5)));
            futureList.add(executorService.submit(new SquareCallable(7)));
            futureList.add(executorService.submit(new SumCallable(new int[]{1, 2, 3, 4, 5})));
            futureList.add(executorService.submit(new FactorialCallable(6)));
            futureList.add(executorService.submit(new SquareCallable(10)));
            
            System.out.println("✓ All tasks submitted\n");
            
            // Retrieve results
            System.out.println("--- Retrieving Results ---");
            int taskNumber = 1;
            int totalSum = 0;
            
            for (Future<Integer> future : futureList) {
                try {
                    Integer result = future.get(); // Blocking call - waits for result
                    System.out.println("Task " + taskNumber + " result: " + result);
                    totalSum += result;
                    taskNumber++;
                } catch (Exception e) {
                    System.out.println("✗ Task " + taskNumber + " failed: " + e.getMessage());
                }
            }
            
            System.out.println("\nTotal sum of all results: " + totalSum);
            
            // Information about executor service
            System.out.println("\n--- ExecutorService Information ---");
            System.out.println("Thread pool size: 3");
            System.out.println("Total tasks submitted: " + futureList.size());
            System.out.println("Completed tasks: " + futureList.stream()
                .filter(Future::isDone)
                .count());
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        } finally {
            // Shutdown executor service
            executorService.shutdown();
            System.out.println("\n✓ ExecutorService shutdown");
        }
        
        System.out.println("\n=== Benefits of Executor Service ===");
        System.out.println("1. Thread pooling - reuse threads");
        System.out.println("2. Callable tasks can return results");
        System.out.println("3. Future.get() allows waiting for task completion");
        System.out.println("4. Built-in exception handling");
        System.out.println("5. Managed lifecycle (shutdown)");
        System.out.println("6. Scalable execution of parallel tasks");
    }
}
