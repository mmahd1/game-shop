package nl.hva;

import nl.hva.item.AbstractItem;
import nl.hva.item.Rarity;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class AbstractItemTest {

    @Test
    public void T01_AbstractItemCannotBeInstantiated() {
        // Check if the abstract modifier is set
        assertTrue((AbstractItem.class.getModifiers() & 0x00000400) != 0,
                "AbstractItem should be abstract");
    }

    @Test
    public void T02_AbstractItemReferenceCanHoldSubclassInstance() {
        AbstractItem item = new TestItem(
                "Polymorphic Item",
                50,
                Rarity.COMMON
        );

        assertNotNull(item);
    }

    @Test
    public void T03_GetRarityReturnsCorrectValue() {
        AbstractItem item = new TestItem(
                "Rare Item",
                100,
                Rarity.RARE
        );

        assertEquals(Rarity.RARE, item.getRarity(),
                "getRarity() should return the rarity set in the constructor");
    }

    @Test
    public void T04_GetEffectIsImplementedBySubclass() {
        AbstractItem item = new TestItem(
                "Effect Item",
                10,
                Rarity.UNCOMMON
        );

        assertEquals("Test effect", item.getEffect(),
                "getEffect() should return the implementation from the subclass");
    }
}
