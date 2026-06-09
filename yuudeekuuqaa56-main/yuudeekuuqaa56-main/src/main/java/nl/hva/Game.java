package nl.hva;


import nl.hva.utils.Shop;
import nl.hva.utils.Terminal;
import nl.hva.utils.TextColor;

public class Game {

    // TODO: Create a Merchant and Player class

    public Game() {
        initialize();
    }

    public void start() {
        Shop.displayIntro();

        boolean running = true;

        while (running) {
            // --- Display menu ---
            Shop.displayMenu();

            // --- Get user choice ---
            int choice = Terminal.getInt("Your choice: ");

            switch (choice) {
                case 1 -> viewShopInventory();
                case 2 -> buyItem();
                case 3 -> sellItem();
                case 4 -> viewPlayerInventory();
                case 0 -> {
                    Terminal.println("Goodbye, adventurer! May your journeys be safe.", TextColor.BLUE);
                    running = false;
                }
                default -> Terminal.println("Theron raises an eyebrow. That’s not an option, traveler.", TextColor.RED);
            }
        }
    }

    private void initialize() {
        // TODO uncomment after implementation
//        var playerInventory = new Inventory<>();
//        playerInventory.add(new Potion("Health Potion", 30, Rarity.COMMON, 20));
//        playerInventory.add(new Weapon("Rusty Sword", 15, Rarity.COMMON, 20));
//        player = new Player(100, playerInventory);
//
//        var shopInventory = new Inventory<>();
//        shopInventory.add(new Weapon("Oak Shortbow", 25, Rarity.UNCOMMON, 40));
//        shopInventory.add(new Weapon("Obsidian Mace", 110, Rarity.LEGENDARY, 200));
//        shopInventory.add(new Weapon("Steel Longsword", 20, Rarity.COMMON, 50));
//        merchant = new Merchant(shopInventory);
    }

    private void viewShopInventory() {
        Terminal.println("\n--- Merchant z ---", TextColor.CYAN);

        // TODO: implement logic
    }

    private void viewPlayerInventory() {
        Terminal.println("\n--- Your Inventory ---", TextColor.CYAN);

        // TODO: implement logic
    }

    private void buyItem() {
        // TODO: implement logic (use Terminal.getString() for input)
        String itemName = Terminal.getString("Type the name of the item you want to buy: ");
        System.out.println("ItemName: " + itemName); // can be removed
    }

    private void sellItem() {
        // TODO: implement logic
        var itemName = Terminal.getString("Type the name of the item you want to sell: ");
        System.out.println("ItemName: " + itemName); // can be removed
    }
}
