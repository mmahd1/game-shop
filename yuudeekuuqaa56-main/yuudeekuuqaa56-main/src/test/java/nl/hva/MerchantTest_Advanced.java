package nl.hva;

import nl.hva.exception.InsufficientGoldException;
import nl.hva.exception.ItemNotFoundException;
import nl.hva.item.AbstractItem;
import nl.hva.item.Rarity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
class MerchantTest_Advanced {

    private Merchant merchant;
    private Player player;
    private Inventory<AbstractItem> shopInventory;
    private Inventory<AbstractItem> playerInventory;

    @BeforeEach
    void setup() {
        shopInventory = new Inventory<>();
        merchant = new Merchant(shopInventory);

        playerInventory = new Inventory<>();
        player = new Player(100, playerInventory);
    }

    @Test
    void T01_MerchantInventoryUsesInjectedInventory() {
        assertSame(shopInventory, merchant.getInventory());
    }

    @Test
    void T02_SellToPlayer_ItemDoesNotExist_ThrowsException() {
        assertThrows(
                ItemNotFoundException.class,
                () -> merchant.sellToPlayer(player, "NonExistingItem")
        );

        assertEquals(100, player.getGold());
        assertTrue(playerInventory.getItems().isEmpty());
    }

    @Test
    void T03_SellToPlayer_PlayerCannotAfford_ThrowsException() {
        AbstractItem expensiveItem =
                new TestItem("Diamond Sword", 500, Rarity.RARE);
        shopInventory.add(expensiveItem);

        assertThrows(
                InsufficientGoldException.class,
                () -> merchant.sellToPlayer(player, "Diamond Sword")
        );

        assertEquals(100, player.getGold());
        assertNotNull(shopInventory.findByName("Diamond Sword"));
        assertTrue(playerInventory.getItems().isEmpty());
    }

    @Test
    void T04_SellToPlayer_PlayerBuysItem_ItemTransferredAndGoldReduced() throws InsufficientGoldException, ItemNotFoundException {
        AbstractItem potion =
                new TestItem("Health Potion", 50, Rarity.COMMON);
        shopInventory.add(potion);

        merchant.sellToPlayer(player, "Health Potion");

        assertEquals(50, player.getGold());
        assertNotNull(playerInventory.findByName("Health Potion"));
        assertNull(shopInventory.findByName("Health Potion"));
    }

    @Test
    void T05_BuyFromPlayer_ItemDoesNotExist_ThrowsException() {
        assertThrows(
                ItemNotFoundException.class,
                () -> merchant.buyFromPlayer(player, "Ghost Item")
        );

        assertEquals(100, player.getGold());
        assertTrue(shopInventory.getItems().isEmpty());
    }

    @Test
    void T06_BuyFromPlayer_GoldIncreasedAndItemRemoved() throws ItemNotFoundException {
        AbstractItem potion =
                new TestItem("Health Potion", 50, Rarity.COMMON);
        playerInventory.add(potion);

        merchant.buyFromPlayer(player, potion.getName());

        assertEquals(140, player.getGold()); // 100 + 80% of 50
        assertNull(playerInventory.findByName("Health Potion"));
        assertNotNull(shopInventory.findByName("Health Potion"));
    }
}
