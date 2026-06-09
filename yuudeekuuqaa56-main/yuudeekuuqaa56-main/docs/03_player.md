# 3. Player

The Player class represents the adventurer interacting with the shop. The player has gold and an inventory containing items.

## Goals

- Creating a class with fields and a constructor
- Using your Inventory class
- Writing getters and setters
- Managing object references between classes (Player and Inventory)

---

## Class Diagram

{% include "assets/diagrams/player_trading_diagram.md" %}

---

## Steps

<div class="checklist-progress"></div>


<input type="checkbox" data-task="player-create-class"> **Create the Player class** in `nl.hva` package.

---

<input type="checkbox" data-task="merchant-add-fields"> Add the required fields and constructor (see class diagram)  

- `gold` → stores the amount of gold the player has  
- `inventory` → stores the items the player owns

---

<input type="checkbox" data-task="player-utility-methods"> Create the utility methods (see class diagram).

- `addGold(int amount)` → adds the amount provided to the gold stack.  
  _Note: it should not be possible to add negative values._
- `spendGold(int amount)` → removes the amount provided from the gold stack.  
  _Note: the gold cannot go below 0; for now just prevent reduction if not enough gold._
- `canAfford(int price)` → checks if the player has enough gold to buy an item with the given price.
- `findItemByName` → returns item from players' inventory.
- `addToInventory(AbstractItem item)` → adds an item to the inventory.
- `removeFromInventory(AbstractItem item)` → removes an item from the inventory.
---

<input type="checkbox" data-task="player-getters-setters"> Create getters

- `getGold()` → returns the current gold amount

---

## Testing the Player Class

<div class="checklist-progress"></div>

<input type="checkbox" data-task="player-test-failures"> **Check the test results**  

- Uncomment the `PlayerTest.java` file if it is commented out.
- Verify that all tests succeed.