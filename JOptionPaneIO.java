import javax.swing.JOptionPane;

/**
 * Question 1b: Dialog Box Input and Output using JOptionPane
 * Demonstrates showInputDialog() and showMessageDialog()
 */
public class JOptionPaneIO {
    public static void main(String[] args) {
        System.out.println("=== JOPTIONPANE INPUT AND OUTPUT ===");

        // Use showInputDialog() to ask for the user's favorite food
        String favoriteFood = JOptionPane.showInputDialog(
            null,
            "What is your favorite food?",
            "Food Input",
            JOptionPane.QUESTION_MESSAGE
        );

        // Use showInputDialog() to ask for the user's favorite color
        String favoriteColor = JOptionPane.showInputDialog(
            null,
            "What is your favorite color?",
            "Color Input",
            JOptionPane.QUESTION_MESSAGE
        );

        // Build the output message
        String message = "Your favorite food is " + favoriteFood +
                         " and favorite color is " + favoriteColor;

        // Use showMessageDialog() to display the result
        JOptionPane.showMessageDialog(
            null,
            message,
            "Your Preferences",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Also print to console for reference
        System.out.println("=== JOPTIONPANE OUTPUT ===");
        System.out.println("[Dialog box shows: " + message + "]");
    }
}