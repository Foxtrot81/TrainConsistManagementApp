import java.util.Scanner;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 14: Handle Invalid Bogie Capacity (Exception Handling)
 * * Description:
 * This class ensures the application remains stable even when
 * users provide malformed or illogical numeric input.
 * * Key Concepts:
 * - try-catch: Captures and handles exceptions.
 * - NumberFormatException: Handled when non-numeric text is entered.
 * - Custom Logic: Validates that capacity is not negative.
 * * @author Developer
 * @version 14.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Display welcome banner
        System.out.println("==============================================");
        System.out.println(" UC14 - Handle Invalid Bogie Capacity ");
        System.out.println("==============================================\n");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Registering a new Bogie...");
        System.out.print("Enter Bogie Name: ");
        String name = scanner.nextLine();

        try {
            System.out.print("Enter Seating Capacity: ");
            String input = scanner.nextLine();

            // Attempt to parse the string into an integer
            int capacity = Integer.parseInt(input);

            // Domain Rule: Capacity cannot be negative
            if (capacity < 0) {
                System.out.println("ERROR: Capacity cannot be negative. Bogie rejected.");
            } else {
                System.out.println("\nSUCCESS: Bogie Registered!");
                System.out.println("Details: " + name + " | Capacity: " + capacity);
            }

        } catch (NumberFormatException e) {
            // This block executes if the user enters "abc" or "70.5"
            System.out.println("CRITICAL ERROR: Invalid numeric format entered.");
            System.out.println("System Message: Please enter whole numbers only.");
        } finally {
            // Cleanup: Close the scanner to prevent memory leaks
            scanner.close();
            System.out.println("\nUC14 exception handling routine completed.");
        }
    }
}