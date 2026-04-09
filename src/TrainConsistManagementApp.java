import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 8: Filter Passenger Bogies Using Streams
 * * Description:
 * This class uses the Stream API to filter bogies based on
 * seating capacity threshold.
 * * At this stage, the application:
 * - Uses functional style programming
 * - Filters bogies with capacity > 60
 * - Demonstrates the filter() and collect() operations
 * - Keeps the original list immutable/unchanged
 * * @author Developer
 * @version 8.0
 */
public class TrainConsistManagementApp {

    // Modeling the Bogie object (reused from UC7 logic)
    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " (Capacity: " + capacity + ")";
        }
    }

    public static void main(String[] args) {

        // Display welcome banner for UC8
        System.out.println("==============================================");
        System.out.println(" UC8 - Filter Passenger Bogies (Streams) ");
        System.out.println("==============================================\n");

        // 1. Initialize the bogie list
        List<Bogie> allBogies = new ArrayList<>();
        allBogies.add(new Bogie("Sleeper", 72));
        allBogies.add(new Bogie("AC Chair", 56));
        allBogies.add(new Bogie("First Class", 24));
        allBogies.add(new Bogie("General", 90));

        System.out.println("Original Bogie List:");
        allBogies.forEach(System.out::println);

        // 2. Stream Pipeline: Filter and Collect
        // Goal: Select only high-capacity bogies (> 60 seats)
        List<Bogie> highCapacityBogies = allBogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        // 3. Display Filtered Results
        System.out.println("\n--- Filtered Results (Capacity > 60) ---");
        if (highCapacityBogies.isEmpty()) {
            System.out.println("No bogies match the criteria.");
        } else {
            highCapacityBogies.forEach(System.out::println);
        }

        // 4. Verify Original Integrity (As per Test Case Requirements)
        System.out.println("\nVerification: Original list size remains " + allBogies.size());

        System.out.println("\nUC8 stream filtering completed successfully...");
    }
}