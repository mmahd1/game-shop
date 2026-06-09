```mermaid
classDiagram

    class AbstractItem {
        - name : String
        - price : int
        - rarity : Rarity
        + AbstractItem(name : String, price : int, rarity : Rarity)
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

    class Inventory~T~ {
        - items : List<T>
        + add(item : T)
        + remove(item : T)
        + findByName(name : String) T
        + getItems() List<T>
    }

    class Rarity {
        <<enumeration>>
        COMMON
        UNCOMMON
        RARE
        LEGENDARY
    }

%% Inheritance (is-a)
    AbstractItem <|-- Weapon
    AbstractItem <|-- Potion

%% Containment (has-a)
    Inventory "1" o-- "0..*" AbstractItem : contains

%% Enum usage (attribute)
    AbstractItem "0..*" --> "1" Rarity : has

```