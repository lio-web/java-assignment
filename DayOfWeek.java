import java.util.Scanner;

/**
 * Question 3c: Switch Statement - Day of Week
 * Uses switch to map numbers 1-7 to days of the week
 */
public class DayOfWeek {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== DAY OF WEEK ===");

        // Accept a number from 1 to 7
        System.out.print("Enter number (1-7): ");
        int dayNumber = scanner.nextInt();

        // Switch statement to display the corresponding day
        switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                // Default case handles any invalid input outside 1-7
                System.out.println("Error: Invalid input! Please enter a number between 1 and 7.");
                break;
        }

        scanner.close();
    }
}