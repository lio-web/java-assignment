/**
 * Question 4a: for Loop - Sum of Even Numbers
 * Uses a for loop to find even numbers between 1 and 100
 */
public class ForLoop {
    public static void main(String[] args) {
        System.out.println("=== SUM OF EVEN NUMBERS (1 to 100) ===");

        int sum   = 0; // accumulates the sum of even numbers
        int count = 0; // counts how many even numbers there are

        // for loop iterates from 1 to 100 inclusive
        for (int i = 1; i <= 100; i++) {
            // Check if the current number is even using modulus
            if (i % 2 == 0) {
                sum += i;   // add to sum
                count++;    // increment count
            }
        }

        // Calculate the average
        double average = (double) sum / count;

        // Display the results
        System.out.println("Sum of even numbers: " + sum);
        System.out.println("Count of even numbers: " + count);
        System.out.println("Average of even numbers: " + average);
    }
}