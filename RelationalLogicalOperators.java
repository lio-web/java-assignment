import java.util.Scanner;

/**
 * Question 2b: Relational and Logical Operators
 * Demonstrates >, <, ==, && (AND), || (OR) operators
 */
public class RelationalLogicalOperators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== NUMBER COMPARISON ===");

        // Accept two integers from the user
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        // Relational operators: compare the two numbers
        System.out.println(num1 + " is greater than " + num2 + ": " + (num1 > num2));
        System.out.println(num1 + " is less than " + num2 + ": "    + (num1 < num2));
        System.out.println(num1 + " is equal to "  + num2 + ": "    + (num1 == num2));

        // Logical AND: both numbers are even (remainder when divided by 2 equals 0)
        boolean bothEven = (num1 % 2 == 0) && (num2 % 2 == 0);
        System.out.println("Both numbers are even: " + bothEven);

        // Logical OR: at least one number is positive (greater than 0)
        boolean atLeastOnePositive = (num1 > 0) || (num2 > 0);
        System.out.println("At least one number is positive: " + atLeastOnePositive);

        scanner.close();
    }
}