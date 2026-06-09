package nl.hva.item;

public class Weapon extends AbstractItem {
    private int damage;

    public Weapon (String name, int price, Rarity rarity, int damage) {
        super(name,price, rarity);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public String getEffect() {
        return "Deals " + damage + " damage" ;
    }
}
