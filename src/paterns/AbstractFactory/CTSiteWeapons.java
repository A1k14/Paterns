package paterns.AbstractFactory;

class CTSiteWeapons extends SpeciesGuns {
    @Override
    public Guns getGuns(String type) {
        if ("usp".equals(type)) {
            return new usp();
        }
        else if ("m4a4".equals(type)) {
            return new m4a4();
        }
        return null;
    }
}
