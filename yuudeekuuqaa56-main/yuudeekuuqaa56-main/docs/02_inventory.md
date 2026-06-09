# 2. Inventory

Now that your items are ready, we need a way to store and manage them. That’s where the Inventory class comes in.

An inventory can belong to a player or a merchant, and it should be generic, so it can hold any type of item: `Weapon`, `Potion`, or future item types.

The goal is to practice concepts in Java such as generics, loops and the list interface.

By the end of this step, you will have a **generic Inventory<T>** class that can store any type of `AbstractItem`.

---

## Class Diagram

{% include "assets/diagrams/player_trading_diagram.md" %}

## Steps

<div class="checklist-progress"></div>

<input type="checkbox" data-task="inventory-create-class"> **Create a new class** called `Inventory` in the `nl.hva` package

---

<input type="checkbox" data-task="inventory-generic"> **Make the class generic** (see class diagram)  
- This ensures only items (`AbstractItem` or its subclasses) can be added

---

<input type="checkbox" data-task="inventory-arraylist"> Add a List field to store the items, and initialize it with an ArrayList.

- more about [ArrayList](https://www.w3schools.com/java/java_arraylist.asp)

---

<input type="checkbox" data-task="inventory-methods"> Implement the core inventory methods:

- `add(T item)` → add an item to the inventory  
- `remove(T item)` → remove an item from the inventory  
- `findByName(String name)` → search for an item by name (case-insensitive, use `.equalsIgnoreCase()`)  
- `getItems()` → return the list of all items

---

<input type="checkbox" data-task="inventory-print-table"> Implement the method `printAsTable()` to print the items as a table  

- Option 1: simple `System.out.println()` per item 
- Option 2: formatted output using `System.out.printf()` for neat columns 
- Example format: "%-20s %-12s %-12s %-10s %-15s%n"
- Run `Inventory.T05_PrintAsTableTest()` to see an example

![Example table output](assets/example-table.png)

Tip: 

- To achieve this, you can use the following format: "%-20s %-12s %-12s %-10s %-15s%n"
- To determine if an AbstractItem obiject is a Potion, Weapon or some other type, you can:
    - use [instanceof](https://www.geeksforgeeks.org/java/instanceof-keyword-in-java/)
    - or use [getClass().getSimpleName()](https://www.geeksforgeeks.org/java/class-getsimplename-method-in-java-with-examples/).

---

## Testing the Inventory Class

After implementing your Inventory<T> class, test that you can add, remove, and find items, and that printAsTable() correctly displays the items.

<div class="checklist-progress"></div>

<input type="checkbox" data-task="player-test-failures"> Uncomment & run `InventoryTest.java` to test your code. 

---

<input type="checkbox" data-task="player-test-print-example-test"> Check if `printAsTable()` outputs correctly formatted data 
