import java.util.Scanner;

/**
 * Question 3b: Nested if-else - Tax Calculator
 * Calculates tax based on gender and salary using nested if-else
 */
public class TaxCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== TAX CALCULATOR ===");

        // Accept the employee's gender
        System.out.print("Enter gender (M/F): ");
        String gender = scanner.next().toUpperCase(); // convert to uppercase for consistency

        // Accept the monthly salary
        System.out.print("Enter monthly salary: ");
        double salary = scanner.nextDouble();

        double taxRate;   // tax rate as a decimal
        double taxAmount; // tax amount in KES
        String genderLabel;

        // Nested if-else: outer checks gender, inner checks salary range
        if (gender.equals("M")) {
            genderLabel = "Male";
            if (salary < 30000) {
                taxRate = 0.10; // 10% for males earning less than 30,000
            } else {
                taxRate = 0.15; // 15% for males earning 30,000 and above
            }
        } else if (gender.equals("F")) {
            genderLabel = "Female";
            if (salary < 25000) {
                taxRate = 0.08; // 8% for females earning less than 25,000
            } else {
                taxRate = 0.12; // 12% for females earning 25,000 and above
            }
        } else {
            System.out.println("Error: Invalid gender! Please enter M or F.");
            scanner.close();
            return;
        }

        // Calculate tax amount and net salary
        taxAmount = salary * taxRate;
        double netSalary = salary - taxAmount;

        // Display the results
        System.out.println("\nGender: " + genderLabel);
        System.out.printf("Salary: KES %.2f%n", salary);
        System.out.printf("Tax (%.0f%%): KES %.2f%n", taxRate * 100, taxAmount);
        System.out.printf("Net Salary: KES %.2f%n", netSalary);

        scanner.close();
    }
}