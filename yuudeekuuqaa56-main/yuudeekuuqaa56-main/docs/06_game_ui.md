# 6. Game UI - Connecting Everything Together

Up until now, you have focused on building the **core logic** of the shop:
items, inventories, players, merchants, and exceptions.

In this final step, we will **connect everything together** using a simple **terminal-based user interface.**
No new business logic is required — this is about _using_ what you already built.

By the end of this section:

- The game starts in the terminal
- The player can:
  - View the shop inventory 
  - Buy items from the merchant 
  - Sell items to the merchant 
  - View their own inventory

All interaction happens via the **menu system.**

You will work inside the `Game` class.


---

## The Game Loop

The `start()` method is already provided and should not be changed.

```java
 while (running) {
        // --- Display menu ---
        Story.displayMenu();

        // --- Get user choice ---
        int choice = Terminal.getInt("Your choice: ");

        switch (choice) {
                case 1 -> viewShopInventory();
                case 2 -> buyItem();
                case 3 -> sellItem();
                case 4 -> viewPlayerInventory();
                case 0 -> { running = false; }
                default -> ...
        }
}
```

Your task is to **implement the methods** that are called from this menu.

---

## Your Tasks

<div class="checklist-progress"></div>

<input type="checkbox" data-task="game-fields"> Add fields to the Game class (see class diagram)

- A Player
- A Merchant


<input type="checkbox" data-task="game-initialize"> Uncomment Game.initialize()

- This method sets up the starting state of the game.

---

<input type="checkbox" data-task="game-view-shop"> Implement viewShopInventory()

- Print the merchant’s inventory using printAsTable()

---

<input type="checkbox" data-task="game-view-player"> Implement viewPlayerInventory()

- Display the player’s current gold balance. 
- Output the player’s inventory using printAsTable()

---

<input type="checkbox" data-task="game-buy-item"> Implement buyItem()

- Ask the player for the item name using Terminal.getString(...)
- Call merchant.sellToPlayer(...)
- Catch any exceptions and display the message using Terminal.println(...)

---

<input type="checkbox" data-task="game-sell-item"> Implement sellItem()

- Ask the player for the item name 
- Call merchant.buyFromPlayer(...)
- Catch any exceptions and display the message using Terminal.println(...)

---

## Exception Handling in the UI

Your **business logic already throws exceptions.**
The `Game` class is responsible for handling them gracefully.

Example pattern:
```java
try {
    merchant.sellToPlayer(player, itemName);
} catch (Exception e) {
    Terminal.println(e.getMessage(), TextColor.RED);
}
```

This ensures:

- The game does not crash
- The player receives clear feedback

---

## What You Should Not Do

- Do NOT add buying/selling logic inside Game 
- Do NOT modify inventories directly 
- Do NOT duplicate logic already in Merchant or Player

---

## Final Check

When everything is implemented:

- The menu works without crashing 
- Buying and selling behaves exactly like your tests 
- Errors are shown as readable messages 
- The game feels like a small but complete application


Congratulations! you’ve built a full Java application using:

- Abstraction 
- Generics 
- Exceptions 
- Unit tests 
- A simple UI loop