package nl.hva;

import nl.hva.item.AbstractItem;
import nl.hva.item.Rarity;

class TestItem extends AbstractItem {

    public TestItem(String name, int price, Rarity rarity) {
        super(name, price, rarity);
    }

    @Override
    public String getEffect() {
        return "Test effect";
    }
}
