/**
 * Exercise 10: Number Guessing Game
 * Objective: Implement loops and conditional logic.
 * 
 * A game where the user guesses a randomly generated number between 1 and 100.
 */
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        // Generate a random number between 1 and 100
        int secretNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;
        
        System.out.println("=== Number Guessing Game ===");
        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("Can you guess it?\n");
        
        // Loop until user guesses correctly
        while (guess != secretNumber) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;
            
            if (guess < secretNumber) {
                System.out.println("The number you guessed is too low. Try again!\n");
            } else if (guess > secretNumber) {
                System.out.println("The number you guessed is too high. Try again!\n");
            } else {
                System.out.println("\n✓ Congratulations! You guessed the number correctly!");
                System.out.println("The secret number was: " + secretNumber);
                System.out.println("Number of attempts: " + attempts);
                
                if (attempts <= 5) {
                    System.out.println("Excellent! You are a great guesser!");
                } else if (attempts <= 10) {
                    System.out.println("Good job! You guessed it in a reasonable number of attempts.");
                } else {
                    System.out.println("You took quite a few attempts, but you made it!");
                }
            }
        }
        
        scanner.close();
    }
}
