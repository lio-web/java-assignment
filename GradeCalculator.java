import java.util.Scanner;

/**
 * Question 3a: if-else if Ladder - Grade Calculator
 * Uses JKUAT grading system: A(70-100), B(60-69), C(50-59), D(40-49), E(0-39)
 */
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== GRADE CALCULATOR ===");

        // Accept the student's marks
        System.out.print("Enter student's marks: ");
        int marks = scanner.nextInt();

        // Validate marks range first
        if (marks < 0 || marks > 100) {
            System.out.println("Error: Invalid marks! Marks must be between 0 and 100.");
        }
        // if-else if ladder for JKUAT grading system
        else if (marks >= 70) {
            System.out.println("Grade: A");
            System.out.println("Remark: Excellent");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
            System.out.println("Remark: Very Good");
        } else if (marks >= 50) {
            System.out.println("Grade: C");
            System.out.println("Remark: Good");
        } else if (marks >= 40) {
            System.out.println("Grade: D");
            System.out.println("Remark: Pass");
        } else {
            // marks is 0-39
            System.out.println("Grade: E");
            System.out.println("Remark: Fail");
        }

        scanner.close();
    }
}