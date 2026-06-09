package nl.hva.utils;

import java.util.List;

public class Shop {

    public static void displayIntro() {
        Terminal.println("\n╔════════════════════════════════════════════════════════════════╗", TextColor.CYAN);
        Terminal.println("║                  Welcome to the Legendary                      ║", TextColor.CYAN);
        Terminal.println("║                       Merchant's Shop                          ║", TextColor.CYAN);
        Terminal.println("║     Where players sell their loot and find rare treasures!     ║", TextColor.CYAN);
        Terminal.println("╚════════════════════════════════════════════════════════════════╝\n", TextColor.CYAN);

        Terminal.println("Press ENTER to begin trading...", TextColor.GREEN);
        Terminal.getString("");
    }

    public static void displayMenu() {
        List<String> sayings = List.of(
                "Theron strokes his beard. \"Well? Make your choice, traveler.\"",
                "Theron nods slowly. \"Go on then, what will it be?\"",
                "Theron smiles. \"Take your time, traveler. I'm listening.\""
        );

        String randomSaying = sayings.get((int) (Math.random() * sayings.size()));

        System.out.println("\n" + "=".repeat(60));
        Terminal.println(randomSaying, TextColor.BLUE);
        System.out.println("=".repeat(60));
        System.out.println("[1] View Theron's Shop");
        System.out.println("[2] Buy Item");
        System.out.println("[3] Sell Item");
        System.out.println("[4] View Your Inventory");
        System.out.println("[0] Leave the Merchant's shop");
    }
}
