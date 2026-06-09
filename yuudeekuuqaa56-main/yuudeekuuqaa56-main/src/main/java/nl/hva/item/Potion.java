package nl.hva.item;

public class Potion extends AbstractItem {
    private int restore;

    public Potion (String name, int price, Rarity rarity, int restore) {
        super(name,price, rarity);
        this.restore = restore;
    }

    public int getRestore() {
        return restore;
    }

    @Override
    public String getEffect() {
        return "Restores " + restore + " health" ;
    }
}
