import java.util.ArrayList;
import java.util.List;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 10: Count Total Seats in Train (reduce)
 * * Description:
 * This class uses the Stream API's reduce() method to aggregate
 * the capacities of all bogies into a single total value.
 * * Key Operations:
 * - map(): Extracts the numeric capacity from Bogie objects.
 * - reduce(0, Integer::sum): Aggregates values into a total.
 * * @author Developer
 * @version 10.0
 */
public class TrainConsistManagementApp {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " (" + capacity + " seats)";
        }
    }

    public static void main(String[] args) {

        // Display welcome banner for UC10
        System.out.println("==============================================");
        System.out.println(" UC10 - Count Total Seats in Train (reduce) ");
        System.out.println("==============================================\n");

        // 1. Initialize the bogie list (Source Data)
        List<Bogie> allBogies = new ArrayList<>();
        allBogies.add(new Bogie("Sleeper", 72));
        allBogies.add(new Bogie("AC Chair", 56));
        allBogies.add(new Bogie("First Class", 24));
        allBogies.add(new Bogie("General", 90));

        System.out.println("Current Train Consist:");
        allBogies.forEach(System.out::println);

        // 2. Stream Pipeline: Map and Reduce
        // Step A: stream() - Start the pipeline
        // Step B: map() - Extract only the integer capacity
        // Step C: reduce() - Sum them up starting from an identity of 0
        int totalSeats = allBogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);

        // 3. Display Aggregated Results
        System.out.println("\n----------------------------------------------");
        System.out.println(" TOTAL SEATING CAPACITY : " + totalSeats);
        System.out.println("----------------------------------------------");

        // 4. Verification (as per Test Case Requirements)
        System.out.println("\nVerification Notes:");
        System.out.println("- Original List Size: " + allBogies.size() + " (Unchanged)");
        System.out.println("- Aggregation Logic: 72 + 56 + 24 + 90 = " + totalSeats);

        System.out.println("\nUC10 aggregation completed successfully...");
    }
}