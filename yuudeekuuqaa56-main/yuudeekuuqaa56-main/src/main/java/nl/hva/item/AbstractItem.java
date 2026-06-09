package nl.hva.item;

public abstract class AbstractItem {
    private String name;
    private int price;
    private Rarity rarity;

    public AbstractItem(String name, int price, Rarity rarity) {
        this.name = name;
        this.price = price;
        this.rarity = rarity;
    }

    public String getName() {
        return name;

    }
    public int getPrice(){
        return price;
    }

    public Rarity getRarity() {
        return rarity;
    }
    public abstract String getEffect();
}