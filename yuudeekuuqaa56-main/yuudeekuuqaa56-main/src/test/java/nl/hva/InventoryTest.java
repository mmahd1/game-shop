package nl.hva;

import nl.hva.item.AbstractItem;
import nl.hva.item.Rarity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class InventoryTest {

    private Inventory<AbstractItem> inventory;
    private AbstractItem item1;
    private AbstractItem item2;

    @BeforeEach
    void setup() {
        inventory = new Inventory<>();
        item1 = new TestItem("Sword", 50, Rarity.COMMON);
        item2 = new TestItem("Potion", 25, Rarity.UNCOMMON);
    }


    @Test
    void T01_AddItemIncreasesInventorySize() {
        inventory.add(item1);
        assertEquals(1, inventory.getItems().size());
        inventory.add(item2);
        assertEquals(2, inventory.getItems().size());
    }

    @Test
    void T02_RemoveItemDecreasesInventorySize() {
        inventory.add(item1);
        inventory.add(item2);
        inventory.remove(item1);
        assertEquals(1, inventory.getItems().size());
        assertFalse(inventory.getItems().contains(item1));
    }

    @Test
    void T03_FindByNameReturnsCorrectItem() {
        inventory.add(item1);
        inventory.add(item2);

        AbstractItem found = inventory.findByName("sword");
        assertNotNull(found);
        assertEquals("Sword", found.getName());

        AbstractItem notFound = inventory.findByName("NonExistent");
        assertNull(notFound);
    }

    @Test
    void T04_GetItemsReturnsAllItems() {
        inventory.add(item1);
        inventory.add(item2);

        List<AbstractItem> items = inventory.getItems();
        assertEquals(2, items.size());
        assertTrue(items.contains(item1));
        assertTrue(items.contains(item2));
    }

    @Test
    void T05_PrintAsTableTest() {
        inventory.add(item1);
        inventory.add(item2);

        inventory.printAsTable();
    }
}
