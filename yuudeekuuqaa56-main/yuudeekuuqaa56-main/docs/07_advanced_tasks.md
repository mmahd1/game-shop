# 7. Advanced Tasks 🚀

The core shop game is now complete.
Below are tasks that are more challenging and include less guidance.


Not all tasks are required. Some tasks are **optional** and meant for students who want to go further and deepen their Java skills.

---

## 1. Transaction History (In-memory)

**Goal:**

Keep track of all successful buy and sell transactions during the game, stored only in memory (no database or files).

**Requirements:**

- Create a class called `TransactionHistory`.
- Store all transactions in a `List<String>`.
- Each transaction entry must contain:
    - Item name 
    - Price 
    - Transaction type (BUY or SELL)
    - Timestamp (date and time of the transaction)
- Only successful transactions should be added to the history.
- Allow the player to view transaction history via the menu


--- 
### 1.1 Unit tests for Transaction - optional

Verify that the `TransactionHistory` class behaves correctly.

**Requirements:**

- Write unit tests for `TransactionHistory`.
- At minimum, test:
  - A transaction is added correctly. 
  - A transaction with a negative price is not allowed.

---

## 2. Defensive Programming & Validation

**Goal:**

Make your code more robust.

**Ideas**

- Prevent negative gold amounts
- Disallow null items
- Validate item names (empty strings)

💡 Tip: Combine with custom exceptions.

**Some tests might fail after this. It is your job to refactor those tests!**

---

## 3. Logging System (File I/O) - optional

**Goal:**

Track everything that happens in the shop and save it to a log file.

**Requirements:**

- Create a `GameLogger` (or `Logger`) class
- Each log entry must include:
    - A timestamp (date and time)
    - A clear description of the event
- Log important events such as:
    - Player buys an item
    - Player sells an item
    - Player attempts to buy an item but has insufficient gold
    - Player attempts to buy or sell an item that does not exist
- Logs must be written to a `.txt` file (for example: game-log.txt)

**Example Log output:**

```declarative
[2025-12-17 14:32:10] Player bought "Health Potion" for 50 gold
[2025-12-17 14:33:01] Player tried to buy "Diamond Sword" – insufficient gold
```


**Hints**

- Use standard Java File I/O (FileWriter, BufferedWriter, or Files). 
- Handle exceptions properly (do not crash the game if logging fails). 
- Logging should not affect gameplay logic if the file cannot be written.