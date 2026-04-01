import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 7: Sort Bogies by Capacity (Comparator)
 * * Description:
 * This class demonstrates sorting custom objects using the
 * Comparator interface.
 * * At this stage, the application:
 * - Models bogies as objects (Bogie class)
 * - Stores objects in a dynamic List
 * - Applies custom sorting logic based on capacity
 * * This maps object-oriented data handling and sorting.
 * * @author Developer
 * @version 7.0
 */
public class TrainConsistManagementApp {

    // Inner Bogie class to model passenger bogies
    static class Bogie {
        String name;
        int capacity;

        // Constructor to initialize bogie details
        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " -> " + capacity;
        }
    }

    public static void main(String[] args) {

        // Display welcome banner for UC7
        System.out.println("==============================================");
        System.out.println(" UC7 - Sort Bogies by Capacity (Comparator) ");
        System.out.println("==============================================\n");

        // Create a List of passenger bogie objects
        List<Bogie> bogies = new ArrayList<>();

        // ---- ADD Bogie Objects ----
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("General", 90));

        // Display list before sorting
        System.out.println("Before Sorting:");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        // ---- SORTING Logic ----
        // Use Comparator.comparingInt to sort by the 'capacity' field
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        // Display list after sorting
        System.out.println("\nAfter Sorting by Capacity:");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        System.out.println("\nUC7 sorting completed...");
    }
}