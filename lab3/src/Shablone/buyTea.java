package Shablone;

public class buyTea extends doShop{

    @Override
    public void takeitem() {
        System.out.println("takeitem Tea");
    }

    @Override
    public void paiditem() {
        System.out.println("paiditem Tea");
    }
}
