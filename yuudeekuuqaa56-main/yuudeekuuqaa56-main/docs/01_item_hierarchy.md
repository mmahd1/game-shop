# 1. Item Hierarchy

In this step, you will implement the **item hierarchy** for the shop. Items are objects that the player can buy, sell, and manage in their inventory.

The items in the shop are organized using inheritance. All items share common properties, such as name, price, and rarity, while specific item types like Weapon or Potion have their own unique characteristics.

The goal is to practice key **object-oriented programming** concepts in Java:

- Abstract classes 
- Inheritance 
- Enums 
- Overriding methods 
- Constructors and super() usage
  

By the end of this step, you will have an abstract base class `AbstractItem` and concrete subclasses `Weapon` and `Potion`.

---

## Class Diagram

{% include "assets/diagrams/item_hierarchy_diagram.md" %}

---

## Rarity

Items are categorized by how common or rare they are. This is implemented using a Java [enum](https://www.w3schools.com/java/java_enums.asp)  Rarity.

<div class="checklist-progress"></div>

<input type="checkbox" data-task="item-rarity-enum"> Create the enum `Rarity` in `/item`


---

<input type="checkbox" data-task="item-rarity-impl"> Add constants: COMMON, UNCOMMON, RARE, LEGENDARY


---

## AbstractItem

`AbstractItem` is an **abstract class** representing any object that can be bought or sold in the shop. 

It defines shared properties for all items and a method to describe the item’s effect.

<div class="checklist-progress"></div>

<input type="checkbox" data-task="abstractitem-class"> Create `AbstractItem` in `/item` package

---

<input type="checkbox" data-task="abstractitem-abstract"> **Make the class abstract**

---

<input type="checkbox" data-task="abstractitem-fields"> Add the required fields and constructor (see class diagram)

---

<input type="checkbox" data-task="abstractitem-effect"> Add **abstract method** `getEffect()`

---

<input type="checkbox" data-task="abstractitem-getters"> Create **getters** for each field



💡 **Tips**:

- You **cannot instantiate** `AbstractItem` directly. Only its subclasses can be created.
- Use `super()` in subclasses to initialize shared fields.
- getEffect() is overridden in each subclass to describe the item.

---

## Weapon & Potion

The Weapon and the Potion classes are subclasses of `AbstractItem` representing items that **deal damage** or **restore health**.
See the class diagram for the details.

<div class="checklist-progress"></div>

<input type="checkbox" data-task="weapon-potion-create"> **Create both classes** `Weapon` and `Potion` extending `AbstractItem`

---

<input type="checkbox" data-task="weapon-potion-fields"> Add subclass-specific fields

---

<input type="checkbox" data-task="weapon-potion-constructor"> **Create the constructor**  

- Tip: call `super()` to initialize the fields inherited from  `AbstractItem`.

---

<input type="checkbox" data-task="weapon-potion-effect"> **Override the abstract method** `getEffect()` to return a string describing the effect  

- Examples: `"Deals 10 damage"` for weapons, `"Restores 25 health"` for potions

---

<input type="checkbox" data-task="weapon-potion-getters"> **Create getters** for the subclass-specific fields

---

## Testing the item hierarchy 

After implementing `Rarity`, `AbstractItem`, `Weapon`, and `Potion`, you should **verify that your classes work correctly** before moving on to inventory or shop logic.


<div class="checklist-progress"></div>

<input type="checkbox" data-task="unit-tests"> Run `AbstractItemTest.java`. Ensure all tests pass before continuing.
