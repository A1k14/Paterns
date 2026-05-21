package Visitor;

public class PowerCalculator implements Visitor {
    private int totalPower = 0;

    @Override
    public void visitWeapon(Weapon weapon) {
        totalPower += weapon.getDamage() * 2;
    }

    @Override
    public void visitArmor(Armor armor) {
        totalPower += armor.getDefense() * 3;
    }

    public int getTotalPower() {
        return totalPower;
    }
}
