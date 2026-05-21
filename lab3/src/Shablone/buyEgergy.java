package Shablone;

public class buyEgergy extends doShop
{


    @Override
    public void takeitem() {
        System.out.println("buyEgergy");
    }

    @Override
    public void paiditem() {
        System.out.println("paidEgergy");
    }
}
