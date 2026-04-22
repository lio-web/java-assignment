import java.util.Scanner;

/**
 * Question 5b: Array Search - Linear Search
 * DIT 0403 - Advanced Object Oriented Programming
 * Implements linear search and counts comparisons made
 */
public class LinearSearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== LINEAR SEARCH ===");

        // Pre-defined array of 10 integers
        int[] array = {23, 45, 12, 67, 34, 89, 56, 78, 90, 33};

        // Display the array
        System.out.print("Array: [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        // Accept the search key from the user
        System.out.print("Enter number to search: ");
        int searchKey = scanner.nextInt();

        // Perform linear search
        int foundIndex    = -1;  // -1 means not found
        int comparisons   = 0;   // counts each comparison made

        for (int i = 0; i < array.length; i++) {
            comparisons++; // count this comparison
            if (array[i] == searchKey) {
                foundIndex = i; // record the index of first occurrence
                break;          // stop searching after first match
            }
        }

        // Display search results
        if (foundIndex != -1) {
            System.out.println(searchKey + " found at index " + foundIndex);
        } else {
            System.out.println("Element not found");
        }

        System.out.println("Total comparisons: " + comparisons);

        scanner.close();
    }
}