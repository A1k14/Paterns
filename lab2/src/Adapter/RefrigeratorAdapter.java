package Adapter;

public class RefrigeratorAdapter implements OpenRefrigerator {
    private final Refrigerator refrigerator = new Refrigerator();

    @Override
    public void openRefrigerator() {
        refrigerator.openedRefrigerators();

    }

}
