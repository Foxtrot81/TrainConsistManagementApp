import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 9: Group Bogies by Type (groupingBy)
 * * Description:
 * This class uses the Stream API to categorize bogies into
 * groups based on their type/name.
 * * Key Concepts:
 * - stream(): Converts the list to a stream
 * - Collectors.groupingBy(): Organizes data into a Map
 * - Map<String, List<Bogie>>: The structured output format
 * * @author Developer
 * @version 9.0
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
            return "Bogie{name='" + name + "', capacity=" + capacity + "}";
        }
    }

    public static void main(String[] args) {

        // Display welcome banner
        System.out.println("==============================================");
        System.out.println(" UC9 - Group Bogies by Type (groupingBy) ");
        System.out.println("==============================================\n");

        // 1. Initialize the bogie list with some duplicates for grouping
        List<Bogie> allBogies = new ArrayList<>();
        allBogies.add(new Bogie("Sleeper", 72));
        allBogies.add(new Bogie("AC Chair", 56));
        allBogies.add(new Bogie("Sleeper", 72)); // Second Sleeper
        allBogies.add(new Bogie("First Class", 24));
        allBogies.add(new Bogie("AC Chair", 56)); // Second AC Chair

        System.out.println("Original Flat Bogie List:");
        allBogies.forEach(System.out::println);

        // 2. Stream Pipeline: Grouping by Name
        // We transform the flat List into a Map categorized by bogie name
        Map<String, List<Bogie>> groupedBogies = allBogies.stream()
                .collect(Collectors.groupingBy(b -> b.name));

        // 3. Display the Grouped Results
        System.out.println("\n--- Grouped Bogie Report ---");
        groupedBogies.forEach((type, list) -> {
            System.out.println("Category: " + type + " | Count: " + list.size());
            list.forEach(b -> System.out.println("  -> " + b));
        });

        // 4. Verification (as per Test Case Requirements)
        System.out.println("\nVerification: Total Categories found: " + groupedBogies.size());
        System.out.println("Original list integrity check: Size remains " + allBogies.size());

        System.out.println("\nUC9 data grouping completed successfully...");
    }
}