```mermaid
classDiagram

class Player {
  - gold : int
  - inventory : Inventory<AbstractItem>
  + addGold(amount : int)
  + spendGold(amount : int)
  + canAfford(price : int) boolean
  + addToInventory(item: AbstractItem)
  + removeFromInventory(item : AbstractItem)
  + viewInventory()
}

class Merchant {
  - inventory : Inventory<AbstractItem>
  + sellToPlayer(player : Player, itemName : String)
  + buyFromPlayer(player : Player, itemName : String)
  + viewInventory()
}

class Inventory~T~ {
  - items : List<T>
  + add(item : T)
  + remove(item : T)
  + findByName(name : String) T
  + getItems() List<T>
}

class AbstractItem {
  - name : String
  - price : int
}

%% Ownership / has-a relationships
Player "1" *-- "1" Inventory : owns
Merchant "1" *-- "1" Inventory : owns

%% Containment relationship
Inventory "1" o-- "0..*" AbstractItem : contains

```
