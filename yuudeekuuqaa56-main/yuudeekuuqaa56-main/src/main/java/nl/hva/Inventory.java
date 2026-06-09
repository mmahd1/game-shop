package nl.hva;

import nl.hva.item.AbstractItem;
import java.util.ArrayList;
import java.util.List;

public class Inventory<T extends AbstractItem> {

    private List<T> items;

    public Inventory() {
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        items.add(item);
    }

    public void remove(T item) {
        items.remove(item);
    }

    public T findByName(String name) {
        for (T item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public void printAsTable() {
        System.out.printf("%-20s %-12s %-12s %-10s %-15s%n",
                "Name", "Type", "Rarity", "Price", "Effect");
        System.out.println("--------------------------------------------------------------------------");

        for (T item : items) {
            System.out.printf("%-20s %-12s %-12s %-10d %-15s%n",
                    item.getName(),
                    item.getClass().getSimpleName(),
                    item.getRarity(),
                    item.getPrice(),
                    item.getEffect());
        }
    }

    public List<T> getItems() {
        return items;
    }
}
