/**
 * Question 4d: Nested Loop - Pattern Printing
 * Uses nested for loops to print two star patterns
 */
public class NestedLoops {
    public static void main(String[] args) {
        System.out.println("=== PATTERNS ===");

        // ---- Pattern 1: Increasing stars (left-aligned triangle) ----
        System.out.println("Pattern 1:");
        // Outer loop controls the row (1 to 5)
        for (int row = 1; row <= 5; row++) {
            // Inner loop prints 'row' number of stars on each line
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println(); // move to next line after each row
        }

        System.out.println(); // blank line between patterns

        // ---- Pattern 2: Decreasing stars (inverted left-aligned triangle) ----
        System.out.println("Pattern 2:");
        // Outer loop starts at 5 and decreases to 1
        for (int row = 5; row >= 1; row--) {
            // Inner loop prints 'row' number of stars on each line
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println(); // move to next line after each row
        }
    }
}