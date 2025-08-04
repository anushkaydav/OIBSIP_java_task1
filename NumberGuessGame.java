import java.util.Scanner;
import java.util.Random;

public class NumberGuessGame {

    public static void main(String[] args) {
        // Create Scanner to take user input
        Scanner input = new Scanner(System.in);
        // Create Random object to generate random number
        Random random = new Random();

        // Generate number between 1 and 100
        int targetNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("Try to guess the number between 1 and 100.");

        // Loop until the user guesses the correct number
        while (guess != targetNumber) {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();
            attempts++;

            if (guess < 1 || guess > 100) {
                System.out.println("Only numbers from 1 to 100 are allowed.");
            } else if (guess < targetNumber) {
                System.out.println("Too low. Try a higher number.");
            } else if (guess > targetNumber) {
                System.out.println("Too high. Try a lower number.");
            } else {
                System.out.println("Correct! You guessed the number in " + attempts + " attempt(s).");
            }
        }

        // Close scanner
        input.close();
    }
}