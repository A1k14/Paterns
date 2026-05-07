package Visitor;

public class Armor implements Equipment {
    private int defense;

    public Armor(int defense) {
        this.defense = defense;
    }

    public int getDefense() {
        return defense;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitArmor(this);
    }
}
