package nl.hva;

import nl.hva.exception.ItemNotFoundException;
import nl.hva.item.AbstractItem;

public class Player {
    private int gold;
    private Inventory<AbstractItem> inventory;

    public Player(int gold, Inventory<AbstractItem> playerInventory) {
        this.gold = gold;
        this.inventory = playerInventory;
    }

    public void addGold(int amount){
        if (amount > 0){
            gold += amount;
        }
    }

    public void spendGold(int amount) {
        if (amount > 0 && gold >= amount) {
            gold -= amount;
        }
    }

    public boolean canAfford(int price) {
        return gold >= price;
    }

    public AbstractItem findItemByName(String name) throws ItemNotFoundException {
        return inventory.findByName(name);
    }

    public void addToInventory(AbstractItem item) {
        inventory.add(item);
    }

    public void removeFromInventory(AbstractItem item) {
        inventory.remove(item);
    }

    public void viewInventory() {
        inventory.printAsTable();
    }

    public int getGold() {
        return gold;
    }
}
