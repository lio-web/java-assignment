import java.util.Scanner;

/**
 * Question 1a: Console Input and Output using Scanner
 * Demonstrates use of nextLine(), nextInt(), and nextDouble()
 */
public class ConsoleIO {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CONSOLE INPUT AND OUTPUT ===");

        // Ask for the user's full name using nextLine()
        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();

        // Ask for the user's age using nextInt()
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Ask for the user's height using nextDouble()
        System.out.print("Enter your height in meters: ");
        double height = scanner.nextDouble();

        // Display a welcome message with the entered information
        System.out.println("\n=== CONSOLE OUTPUT ===");
        System.out.println("Welcome " + fullName + "! You are " + age +
                           " years old and " + height + " meters tall.");

        // Close the scanner to free resources
        scanner.close();
    }
}