import java.util.ArrayList;
import java.util.List;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 1: Initialize Train and Display Consist Summary
 * * Description:
 * This class represents the entry point of the Train Consist
 * Management Application.
 * * At this stage, the application:
 * - Creates an empty train consist
 * - Uses a dynamic List to store bogies
 * - Displays initial bogie count
 * - Prints the current state of the train
 * * @author Developer
 * @version 1.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // 1. Display welcome banner as per requirement
        System.out.println("==============================================");
        System.out.println(" === Train Consist Management App ===");
        System.out.println("==============================================\n");

        // 2. Create a dynamic list to store train bogies
        // Using List interface with ArrayList implementation for flexibility
        List<String> trainConsist = new ArrayList<>();

        // 3. Display initialization success message
        System.out.println("Train initialized successfully...");

        // 4. Display initial bogie count using the size() method
        System.out.println("Initial Bogie Count : " + trainConsist.size());

        // 5. Print the current state of the train (will show [] as it is empty)
        System.out.println("Current Train Consist : " + trainConsist);

        // 6. Final status message
        System.out.println("\nSystem ready for operations...");
    }
}