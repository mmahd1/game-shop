package nl.hva;

import nl.hva.exception.InsufficientGoldException;
import nl.hva.exception.ItemNotFoundException;
import nl.hva.item.AbstractItem;

public class Merchant {

    private final Inventory<AbstractItem> inventory;

    public Merchant(Inventory<AbstractItem> inventory) {
        this.inventory = inventory;
    }

    public void sellToPlayer(Player player, String itemName) throws ItemNotFoundException, InsufficientGoldException {
        AbstractItem item = inventory.findByName(itemName);

        if (item == null) {
            throw new ItemNotFoundException(
                    "Item '" + itemName + "' not found in merchant inventory."
            );
        }

        if (!player.canAfford(item.getPrice())) {
            throw new InsufficientGoldException(
                    "You do not have enough gold to buy this item."
            );
        }

        player.spendGold(item.getPrice());
        player.addToInventory(item);
        inventory.remove(item);
    }

    public void buyFromPlayer(Player player, String itemName) throws ItemNotFoundException {
        AbstractItem item = player.findItemByName(itemName);

        if (item == null) {
            throw new ItemNotFoundException(
                    "Item '" + itemName + "' not found in player inventory."
            );
        }

        player.removeFromInventory(item);

        int payout = (int) Math.round(item.getPrice() * 0.8);
        player.addGold(payout);

        inventory.add(item);
    }

    public void viewInventory() {
        inventory.printAsTable();
    }

    public Inventory<AbstractItem> getInventory() {
        return inventory;
    }
}
