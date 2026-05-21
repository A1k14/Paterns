package Visitor;

public class Weapon implements Equipment {
    private int damage;

    public Weapon(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitWeapon(this);
    }
}
