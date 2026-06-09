# Introduction

**Previous year**, you created a text-based adenture game using **TypeScript.** You learned how to create rooms, pick up items, interact with them and solve small puzzles.

In this assignment, you will continue in **Java**. Imagine you have finished your previous game and now have some leftover items in your inventory. You can **sell these items** to a shop or **buy new items** to improve your inventory.

The focus of this assignment is on learning Java, including object-oriented programming with inheritance, interfaces, generics, exceptions, and console input/output.

You will implement:

- A `Player` class with inventory and gold management.
- A `Merchant` (shop) who can buy and sell items.
- Items with different types and rarities
- A **shop system** with a buy rate and gold transactions

This assignment is intentionally simple. You will not use or interact with items in other ways. Your focus is solely on trading and managing your inventory.

---

## Class Diagram

Below is a class diagram of the finished application (note: some getters and setters are not provided. Create them if needed)

{% include "assets/diagrams/class_diagram.md" %}

---

## Project Structure

```
nl.hva
├── exception
│   ├── InsufficientGoldException.java
│   └── ItemNotFoundException.java
├── item
│   ├── AbstractItem.java
│   ├── Potion.java
│   ├── Rarity.java
│   └── Weapon.java
├── utils
│   ├── Shop.java
│   ├── Terminal.java
│   └── TextColor.java
├── Game.java
├── Inventory.java
├── Main.java
├── Merchant.java
└── Player.java
```

**Note: In the starter project, the `item` and `exception` packages do not exist yet. You will need to create them yourself.**


To create a new class (or a package), right-click the target package, select New → Java Class, and enter its name. 
You can also create abstract classes, interfaces, enums, and exceptions this way.

---

## Provided Classes

To help you focus on the shop system, several starter classes are provided:

- **Main.java**
  This is the entry point of the program.

- **Game.java**  
  This class is responsible for managing the game logic and flow. It handles the main menu, user choices, and interactions between the `Player` and the `Merchant`. You will eventually replace the `// TODO comments` with method calls to your implemented classes (Player, Merchant, Inventory).

- **Terminal.java**  
  This utility class handles all console input and output for the game. It provides methods like getString(), getInt(), println().
  You do not need to modify this class, but you should use its methods in the Game class for consistent input/output.

- **TextColor.java**  
  This is an `enum` that defines terminal text colors for output. It is used by `Terminal.java` to color messages (for example: blue for system messages, red for errors, green for success messages).
  You do not need to modify this enum, but you will use it whenever you call Terminal.println() or other output methods to make text colored.

Your task is to implement all **game logic**, including the player, items, inventory, and shop system.

---

## Testing

To help you verify that your implementation works correctly, a set of **unit tests** has been provided. These tests cover all main classes. You can find them in `src/test`

_note: you must uncomment the tests after implementing the class. Otherwise, the tests will not run or will fail due to missing code._

_note 2: All tests should pass once your classes are correctly implemented._

💡 **Tips:**

1. Make sure you follow the UML for class fields and methods. Generate getters and setters where needed.
2. Create the classes in the order provided in the sidebar. Start with the Item hierarchy.
3. Running the tests is a **great way to confirm your implementation is correct** before running `Main.java`.
4. If a test fails, read the error carefully. It often tells you exactly what is missing or incorrect.

