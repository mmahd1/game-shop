# 5. Exceptions in Java

So far, buying and selling items works, but when something goes wrong, the code fails silently.
That’s not ideal.

In this step, you’ll improve your shop logic by introducing **custom exceptions**. Instead of returning early or doing
nothing, your program will now **clearly explain what went wrong.**

This makes your code:

- Easier to debug
- Easier to test
- More professional and realistic

A custom exception typically extends Exception or RuntimeException. or this assignment, RuntimeException is
recommended to keep method signatures clean. More
about [Custom exceptions](https://www.geeksforgeeks.org/java/user-defined-custom-exception-in-java/)

---

## Your Task

<div class="checklist-progress"></div>

<input type="checkbox" data-task="exceptions-creation"> Create the following exceptions in the `/exception` package:

- `ItemNotFoundException`
- `InsufficientGoldException`

---

Now update your existing classes to **throw exceptions instead of failing silently.**

<input type="checkbox" data-task="exceptions-merchant-sell"> Update Merchant.sellToPlayer(...)

- `ItemNotFoundException` if the merchant does not have the requested item
- `InsufficientGoldException` if the player does not have enough gold

---

<input type="checkbox" data-task="exceptions-merchant-buy"> Update Merchant.buyFromPlayer(...)

- `ItemNotFoundException` if the player does not own the item they are trying to sell

### Updating Your Classes

Update these classes to throw the exceptions instead of handling problems silently:

💡 **Tips**:

- Give clear messages such as:
    - "Item 'Sword' not found in merchant inventory."
    - "You do not have enough gold to buy this item."
- Use throws on method signatures where needed:

```java
throw new ItemNotFoundException("Item 'sword' not found in merchant inventory.");
```

## Testing (Advanced)

Now that you have added exception handling, it’s time to run the advanced tests.These tests verify that your shop no
longer fails silently, but instead throws clear and descriptive exceptions when something goes wrong.

<div class="checklist-progress"></div>

<input type="checkbox" data-task="exceptions-run-advanced-tests-uncomment"> Uncomment `MerchantTest_Advanced.java`

---

<input type="checkbox" data-task="exceptions-run-advanced-tests"> Run MerchantTest_Advanced.java

- Run the tests and observe the failures
- The tests now expect exceptions instead of silent returns

**Important**

At this stage, your code has moved on from the basic implementation.

- `MerchantTest.java` was designed for early-return logic
- `MerchantTest_Advanced.java` is designed for exception-based logic

**If all tests in MerchantTest_Advanced.java pass, your implementation is complete and robust. You may now delete
`MerchantTest.java` (or leave it unused), as it is no longer relevant for the exception-based version of the shop.**

💡 **Tips for debugging failing tests**:

If a test fails, carefully read:

- Which exception was expected
- Where it should be thrown
- Then fix the logic in Merchant or Player.

When all advanced tests pass, your shop logic correctly handles both successful actions and error scenarios, just like a
real-world application.