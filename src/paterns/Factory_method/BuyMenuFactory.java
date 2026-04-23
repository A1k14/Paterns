package paterns.Factory_method;

public class BuyMenuFactory {

    public static Weapon buyWeapon(String weaponName) {

        if (weaponName.equals("AK47")) {
            return new AK47();
        } else {
            return new AWP();
        }


    }
}
