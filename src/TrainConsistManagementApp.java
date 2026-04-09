import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 13: Performance Comparison (Loops vs Streams)
 * * Description:
 * This class benchmarks traditional for-loops against Java Streams
 * using nanosecond precision timing.
 * * Key Operations:
 * - System.nanoTime(): Capture precise timestamps.
 * - Loop-based filtering: Traditional imperative approach.
 * - Stream-based filtering: Modern declarative approach.
 * * @author Developer
 * @version 13.0
 */
public class TrainConsistManagementApp {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }
    }

    public static void main(String[] args) {

        // Display welcome banner
        System.out.println("==============================================");
        System.out.println(" UC13 - Performance Comparison (Loop vs Stream) ");
        System.out.println("==============================================\n");

        // 1. Prepare a large dataset of bogies for meaningful benchmarking
        List<Bogie> testData = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            testData.add(new Bogie("Bogie-" + i, (int) (Math.random() * 100)));
        }
        System.out.println("Benchmark starting with " + testData.size() + " bogies...\n");

        // ---- 2. Benchmarking LOOP-BASED Filtering ----
        long startTimeLoop = System.nanoTime();

        List<Bogie> filteredWithLoop = new ArrayList<>();
        for (Bogie b : testData) {
            if (b.capacity > 60) {
                filteredWithLoop.add(b);
            }
        }

        long endTimeLoop = System.nanoTime();
        long durationLoop = endTimeLoop - startTimeLoop;

        // ---- 3. Benchmarking STREAM-BASED Filtering ----
        long startTimeStream = System.nanoTime();

        List<Bogie> filteredWithStream = testData.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        long endTimeStream = System.nanoTime();
        long durationStream = endTimeStream - startTimeStream;

        // 4. Display Results
        System.out.println("--- Execution Time Results ---");
        System.out.println("Loop Duration   : " + durationLoop + " ns");
        System.out.println("Stream Duration : " + durationStream + " ns");

        // 5. Verify Consistency (Test Case Requirement)
        System.out.println("\n--- Consistency Check ---");
        System.out.println("Loop result size   : " + filteredWithLoop.size());
        System.out.println("Stream result size : " + filteredWithStream.size());

        if (filteredWithLoop.size() == filteredWithStream.size()) {
            System.out.println("SUCCESS: Both methods produced identical results.");
        } else {
            System.out.println("ERROR: Result mismatch detected!");
        }

        System.out.println("\nUC13 performance benchmarking completed...");
    }
}

