import java.util.HashMap;
import java.util.Map;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 6: Map Bogie to Capacity (HashMap)
 * * Description:
 * This class associates each bogie with its seating or
 * load capacity using a key-value mapping structure.
 * * At this stage, the application:
 * - Creates a HashMap for bogie-capacity mapping
 * - Inserts capacity values for each bogie
 * - Iterates through map entries
 * - Displays bogie and capacity information
 * * This maps lookup-based access using HashMap.
 * * @author Developer
 * @version 6.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Display welcome banner for UC6
        System.out.println("==============================================");
        System.out.println(" UC6 - Map Bogie to Capacity (HashMap) ");
        System.out.println("==============================================\n");

        // Create a HashMap to store bogie names as Keys and capacities as Values
        // HashMap stores data in key -> value format
        Map<String, Integer> capacityMap = new HashMap<>();

        // ---- INSERT bogie capacities ----
        // put() associates a specific key with a specific value
        capacityMap.put("Sleeper", 72);
        capacityMap.put("AC Chair", 56);
        capacityMap.put("First Class", 24);
        capacityMap.put("Cargo", 120);

        // Display capacity details
        System.out.println("Bogie Capacity Details:");

        // Iterate through the map using entrySet() to access both key and value
        for (Map.Entry<String, Integer> entry : capacityMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Final message
        System.out.println("\nUC6 bogie-capacity mapping completed...");
    }
}