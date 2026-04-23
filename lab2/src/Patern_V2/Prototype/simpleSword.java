package Patern_V2.Prototype;

public class simpleSword implements Sword {

    @Override
    public String swing() {
        return "to intimidate the enemy";
    }

    @Override
    public String throwintohead() {
        return "kill someone";
    }

    @Override
    public int injure() {
        return -5;
    }

}
