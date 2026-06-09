# 4. Merchant

The `Merchant` class represents the shop where the player can buy and sell items. It uses an `Inventory<AbstractItem>` to store its stock and applies a **buy rate of 80%** when purchasing items from the player.

---

## Class Diagram

{% include "assets/diagrams/player_trading_diagram.md" %}


---

## Steps

<div class="checklist-progress"></div>

<input type="checkbox" data-task="merchant-create-class"> **Create the Merchant class** in the `nl.hva` package

---

<input type="checkbox" data-task="merchant-add-fields"> Add the required fields and constructor (see class diagram)

---

<input type="checkbox" data-task="merchant-sell-to-player"> **Implement** `sellToPlayer(Player player, String itemName)`

- Check if the item exists in the merchant’s inventory. If not, return and do nothing.
- If the item exists:
    - Check if the player has enough gold. If not, return and do nothing for now.
    - Deduct the required gold from the player. 
    - Add the item to the player’s inventory. 
    - Remove the item from the merchant’s inventory  

---

<input type="checkbox" data-task="merchant-buy-from-player"> **Implement** `buyFromPlayer(Player player, String itemName)`

- Check if the player owns the item. If not, do nothing for now.
- Remove the item from the player’s inventory  
- Add gold to the player. The shop buys items at **80% of the original item price**
    - Example: item price = 100 → merchant pays 80
        - To calculate percentages or round numbers, you can use the `Math` class like in TypeScript: Math.round(),
        - In Java, Math.round() returns a `long`. This means you **cannot directly assign it to an int variable.**
        - To fix this, **cast** the result to int.  [more about casting in Java](https://www.w3schools.com/java/java_type_casting.asp)
- Add the item to the merchant’s inventory  

---

<input type="checkbox" data-task="merchant-inventory-getter"> **Create** getter for inventory.

--- 

## Testing

<div class="checklist-progress"></div>

<input type="checkbox" data-task="merchant-run-tests"> **Run the provided `MerchantTest.java`** (basic version, not `MerchantTest_Advanced`)

- Uncomment the `MerchantTest.java` file if it is commented out.
- Verify that items move correctly between the merchant’s inventory and the player’s inventory.
- Verify that the player’s gold amount is updated correctly after buying and selling.