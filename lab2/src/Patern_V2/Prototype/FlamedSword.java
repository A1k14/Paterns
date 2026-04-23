package Patern_V2.Prototype;

public class FlamedSword implements Sword {
    private final Sword sword;
    private final int FireDamage = -5;

    public FlamedSword(Sword sword) {
        this.sword = sword;

    }

    @Override
    public String swing() {
        return this.sword.swing();
    }

    @Override
    public String throwintohead() {
        return this.sword.throwintohead();
    }

    @Override
    public int injure() {
        return this.sword.injure() + FireDamage;
    }
}
