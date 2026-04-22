import java.util.Scanner;

/**
 * Question 2c: Remainder Operator (Modulus)
 * DIT 0403 - Advanced Object Oriented Programming
 * Demonstrates the % (modulus) operator for even/odd, divisibility checks
 */
public class ModulusOperator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== EVEN/ODD CHECKER ===");

        // Accept a number from the user
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Determine whether the number is even or odd using modulus
        if (number % 2 == 0) {
            System.out.println(number + " is EVEN");
        } else {
            System.out.println(number + " is ODD");
        }

        // Determine whether the number is divisible by 5
        if (number % 5 == 0) {
            System.out.println(number + " is divisible by 5");
        } else {
            System.out.println(number + " is NOT divisible by 5");
        }

        // Display the remainder when divided by 3
        int remainderBy3 = number % 3;
        System.out.println(number + " divided by 3 gives remainder: " + remainderBy3);

        scanner.close();
    }
}