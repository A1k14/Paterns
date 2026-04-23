package Adapter;

public class kid {
    private final OpenRefrigerator opener;

    public kid(OpenRefrigerator openRefrigerator) {
        opener = openRefrigerator;
    }

    public void openRefrigerators() {
        opener.openRefrigerator();
    }
}
