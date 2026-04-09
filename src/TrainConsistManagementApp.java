import java.util.ArrayList;
import java.util.List;

/**
 * ==============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ==============================================================
 * * Use Case 12: Safety Compliance Check for Goods Bogies
 * * Description:
 * This class enforces safety rules using the allMatch() stream
 * operation to ensure goods bogies carry appropriate cargo.
 * * Safety Rule:
 * - If Bogie Type is "Cylindrical", Cargo MUST be "Petroleum".
 * - Other bogie types (Rectangular/Open) can carry any cargo.
 * * @author Developer
 * @version 12.0
 */
public class TrainConsistManagementApp {

    static class GoodsBogie {
        String type;
        String cargo;

        GoodsBogie(String type, String cargo) {
            this.type = type;
            this.cargo = cargo;
        }

        @Override
        public String toString() {
            return "[" + type + " : " + cargo + "]";
        }
    }

    public static void main(String[] args) {

        // Display welcome banner
        System.out.println("==============================================");
        System.out.println(" UC12 - Safety Compliance Check (Goods) ");
        System.out.println("==============================================\n");

        // 1. Prepare list of goods bogies
        List<GoodsBogie> goodsConsist = new ArrayList<>();
        goodsConsist.add(new GoodsBogie("Rectangular", "Coal"));
        goodsConsist.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsConsist.add(new GoodsBogie("Rectangular", "Grain"));

        // Un-comment the line below to test a safety violation:
        // goodsConsist.add(new GoodsBogie("Cylindrical", "Coal"));

        System.out.println("Current Goods Consist:");
        goodsConsist.forEach(System.out::println);

        // 2. Safety Validation Logic using allMatch()
        // The rule: If type is Cylindrical, then cargo must be Petroleum.
        // Logic: (NOT Cylindrical) OR (Cargo is Petroleum)
        boolean isSafe = goodsConsist.stream().allMatch(bogie -> {
            if (bogie.type.equalsIgnoreCase("Cylindrical")) {
                return bogie.cargo.equalsIgnoreCase("Petroleum");
            }
            return true; // Non-cylindrical bogies pass by default
        });

        // 3. Display Result
        System.out.println("\n----------------------------------------------");
        if (isSafe) {
            System.out.println(" STATUS: SAFETY COMPLIANT (All rules passed) ");
        } else {
            System.out.println(" STATUS: CRITICAL SAFETY VIOLATION DETECTED! ");
        }
        System.out.println("----------------------------------------------");

        System.out.println("\nUC12 safety validation completed successfully...");
    }
}