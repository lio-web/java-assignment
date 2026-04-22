import javax.swing.JOptionPane;

/**
 * Question 1c: Input Conversion using Wrapper Classes
 * Demonstrates Integer.parseInt() to convert String input to integers
 */
public class WrapperClasses {
    public static void main(String[] args) {
        System.out.println("=== ARITHMETIC CALCULATOR ===");

        // Accept two numbers as Strings using JOptionPane
        String input1 = JOptionPane.showInputDialog(
            null,
            "Enter the first number:",
            "Number Input",
            JOptionPane.QUESTION_MESSAGE
        );

        String input2 = JOptionPane.showInputDialog(
            null,
            "Enter the second number:",
            "Number Input",
            JOptionPane.QUESTION_MESSAGE
        );

        // Convert the String inputs to integers using Integer.parseInt()
        int num1 = Integer.parseInt(input1);
        int num2 = Integer.parseInt(input2);

        // Calculate arithmetic results
        int sum        = num1 + num2;
        int difference = num1 - num2;
        int product    = num1 * num2;

        // For quotient: use double division to handle non-integer results
        // Guard against division by zero
        String quotientStr;
        if (num2 != 0) {
            int quotient = num1 / num2;   // integer division as required by sample output
            quotientStr = String.valueOf(quotient);
        } else {
            quotientStr = "Undefined (division by zero)";
        }

        // Build the result message
        String result = "First number: "  + num1       + "\n" +
                        "Second number: " + num2       + "\n" +
                        "Sum: "           + sum        + "\n" +
                        "Difference: "    + difference + "\n" +
                        "Product: "       + product    + "\n" +
                        "Quotient: "      + quotientStr;

        // Display results in a dialog box
        JOptionPane.showMessageDialog(
            null,
            result,
            "Arithmetic Results",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Also print to console
        System.out.println(result);
    }
}