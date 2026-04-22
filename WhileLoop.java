import java.util.Scanner;

/**
 * Question 4b: while Loop - Number Guessing Game
 * DIT 0403 - Advanced Object Oriented Programming
 * Generates a random number and uses a while loop for repeated guessing
 */
public class WhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== NUMBER GUESSING GAME ===");

        // Generate a random number between 1 and 50 using Math.random()
        // Math.random() returns 0.0 to <1.0, so multiply by 50 and add 1
        int secretNumber = (int) (Math.random() * 50) + 1;

        int attempts = 0;    // tracks the number of guesses
        boolean correct = false; // flag to control the loop

        System.out.println("I have chosen a number between 1 and 50. Guess it!");

        // while loop continues until the user guesses correctly
        while (!correct) {
            attempts++;
            System.out.print("Guess #" + attempts + ": ");
            int userGuess = scanner.nextInt();

            if (userGuess < secretNumber) {
                System.out.println("Too low!");
            } else if (userGuess > secretNumber) {
                System.out.println("Too high!");
            } else {
                // User guessed correctly
                correct = true;
                System.out.println("Correct! The number was " + secretNumber + ".");
                System.out.println("You took " + attempts + " attempt" + (attempts == 1 ? "" : "s") + ".");
            }
        }

        scanner.close();
    }
}