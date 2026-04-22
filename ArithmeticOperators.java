import java.util.Scanner;

/**
 * Question 2a: Arithmetic Operators - Circle Calculator

 * Demonstrates arithmetic operators, Math.PI, Math.pow(), and printf()
 */
public class ArithmeticOperators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CIRCLE CALCULATIONS ===");

        // Accept the radius of a circle from the user
        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();

        // Calculate diameter using arithmetic operator (*)
        double diameter = 2 * radius;

        // Calculate circumference using Math.PI
        double circumference = 2 * Math.PI * radius;

        // Calculate area using Math.PI and Math.pow()
        double area = Math.PI * Math.pow(radius, 2);

        // Display results with 2 decimal places using printf()
        System.out.printf("Diameter = %.2f%n", diameter);
        System.out.printf("Circumference = %.2f%n", circumference);
        System.out.printf("Area = %.2f%n", area);

        scanner.close();
    }
}