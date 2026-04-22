import java.util.Scanner;

/**
 * Question 5c: Array Manipulation - Shift and Rotate
 * DIT 0403 - Advanced Object Oriented Programming
 * Demonstrates right shift and left rotation on an array
 */
public class ArrayShiftRotate {

    /** Helper method to print an array in [a, b, c] format */
    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ARRAY SHIFT AND ROTATE ===");

        // Declare an array of 6 integers
        int[] array = new int[6];

        // Accept 6 integers from the user
        System.out.println("Enter 6 integers:");
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }

        // Display the original array
        System.out.print("Original array: ");
        printArray(array);

        // ---- RIGHT SHIFT by 1 position ----
        // Last element moves to the front; all others shift right by one
        int lastElement = array[array.length - 1]; // save the last element
        for (int i = array.length - 1; i > 0; i--) {
            array[i] = array[i - 1]; // shift each element one position to the right
        }
        array[0] = lastElement; // place the saved last element at the front

        System.out.print("After right shift: ");
        printArray(array);

        // ---- LEFT ROTATE by 2 positions ----
        // First two elements move to the end
        for (int rotation = 0; rotation < 2; rotation++) {
            int firstElement = array[0]; // save the first element
            for (int i = 0; i < array.length - 1; i++) {
                array[i] = array[i + 1]; // shift each element one position to the left
            }
            array[array.length - 1] = firstElement; // place the saved element at the end
        }

        System.out.print("After left rotate by 2: ");
        printArray(array);

        scanner.close();
    }
}