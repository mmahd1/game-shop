package nl.hva;

import nl.hva.item.AbstractItem;
import nl.hva.item.Rarity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class PlayerTest {

    private Player player;
    private Inventory<AbstractItem> playerInventory;
    private AbstractItem sword;
    private AbstractItem potion;

    @BeforeEach
    void setUp() {
        playerInventory = new Inventory<>();
        player = new Player(100, playerInventory);
        sword = new TestItem("Sword", 50, Rarity.COMMON);
        potion = new TestItem("Potion", 25, Rarity.UNCOMMON);
    }

    @Test
    void T01_PlayerStartsWithCorrectGold() {
        assertEquals(100, player.getGold());
    }

    @Test
    void T02_AddGoldIncreasesAmount() {
        player.addGold(50);
        assertEquals(150, player.getGold());
    }

    @Test
    void T03_AddGoldWithNegativeAmountDoesNothing() {
        player.addGold(-10);
        assertEquals(100, player.getGold());
    }

    @Test
    void T04_SpendGoldDecreasesAmount() {
        player.spendGold(30);
        assertEquals(70, player.getGold());
    }

    @Test
    void T05_SpendGoldCannotExceedCurrentGold() {
        player.spendGold(150);
        assertEquals(100, player.getGold());
    }

    @Test
    void T06_CanAffordWorksCorrectly() {
        assertTrue(player.canAfford(50));
        assertFalse(player.canAfford(150));
    }

    @Test
    void T07_InventoryStartsEmpty() {
        assertTrue(playerInventory.getItems().isEmpty());
    }

    @Test
    void T08_AddItemToInventory() {
        player.addToInventory(sword);

        assertEquals(1, playerInventory.getItems().size());
        assertTrue(playerInventory.getItems().contains(sword));
    }

    @Test
    void T09_RemoveItemFromInventory() {
        player.addToInventory(sword);
        player.addToInventory(potion);

        player.removeFromInventory(sword);

        assertEquals(1, playerInventory.getItems().size());
        assertFalse(playerInventory.getItems().contains(sword));
        assertTrue(playerInventory.getItems().contains(potion));
    }
}
