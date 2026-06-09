```mermaid
classDiagram

class Player {
  - gold : int
  - inventory : Inventory~AbstractItem~
  + Player(gold : int, inventory : Inventory~AbstractItem~)
  + addGold(amount : int)
  + spendGold(amount : int)
  + canAfford(price : int) boolean
  + findItemByName(name : String)
  + addToInventory(item: AbstractItem)
  + removeFromInventory(item : AbstractItem)
  + viewInventory()
}

class Merchant {
  - inventory : Inventory~AbstractItem~
  + Merchant(inventory : Inventory~AbstractItem~)
  + sellToPlayer(player : Player, itemName : String)
  + buyFromPlayer(player : Player, itemName : String)
  + viewInventory()
}

class Inventory~T~ {
  - items : List<T>
  + add(item : T)
  + remove(item : T)
  + findByName(name : String) T
  + printAsTable()
  + getItems() List<T>
}

class AbstractItem {
  - name : String
  - price : int
  - rarity : Rarity
  + AbstractItem(name: String, price : int, rarity : Rarity)
  + getEffect() String
}

class Weapon {
  - damage : int
  + Weapon(name : String, price : int, rarity : Rarity, damage : int)
  + getDamage() int
}

class Potion {
  - restore : int
  + Potion(name : String, price : int, rarity : Rarity, restore : int)
  + getRestore() int
}

class Rarity {
  <<enumeration>>
  COMMON
  UNCOMMON
  RARE
  LEGENDARY
}

%% Inheritance
AbstractItem <|-- Weapon
AbstractItem <|-- Potion

Player "1" *-- "1" Inventory : owns
Merchant "1" *-- "1" Inventory : owns

Inventory "1" o-- "0..*" AbstractItem : contains

AbstractItem "1" --> "1" Rarity : has
```