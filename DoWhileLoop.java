import java.util.Scanner;

/**
 * Question 4c: do-while Loop - Menu Driven Calculator
 * Uses do-while to keep showing the menu until the user chooses Exit
 */
public class DoWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice; // stores the user's menu selection

        // do-while ensures the menu appears at least once
        do {
            // Display the menu
            System.out.println("\n=== SIMPLE CALCULATOR ===");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            // Process the chosen operation (skip if Exit was chosen)
            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                double num1 = scanner.nextDouble();
                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();

                switch (choice) {
                    case 1:
                        System.out.printf("Result: %.0f + %.0f = %.2f%n", num1, num2, num1 + num2);
                        break;
                    case 2:
                        System.out.printf("Result: %.0f - %.0f = %.2f%n", num1, num2, num1 - num2);
                        break;
                    case 3:
                        System.out.printf("Result: %.0f * %.0f = %.2f%n", num1, num2, num1 * num2);
                        break;
                    case 4:
                        // Handle division by zero with an appropriate message
                        if (num2 == 0) {
                            System.out.println("Error: Division by zero is not allowed!");
                        } else {
                            System.out.printf("Result: %.0f / %.0f = %.2f%n", num1, num2, num1 / num2);
                        }
                        break;
                }
            } else if (choice == 5) {
                System.out.println("Thank you for using the calculator!");
            } else {
                System.out.println("Invalid choice! Please enter 1-5.");
            }

        } while (choice != 5); // loop continues until user selects 5 (Exit)

        scanner.close();
    }
}