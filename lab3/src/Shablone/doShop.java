package Shablone;

public abstract class doShop {

    public final void getshop(){
        takeitem();
        paiditem();
        getcheck();
        gohome();
    }

    public abstract void takeitem();
    public abstract void paiditem();

    public void getcheck(){
        System.out.println("getcheck");
    }

    public void gohome(){
        System.out.println("gohome");
    }
}

