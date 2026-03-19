package paterns.AbstractFactory;

class TSiteWeapons extends SpeciesGuns {

    @Override
    public Guns getGuns(String type) {
        if ("glock".equals(type)) {
            return new glock();
        }
        else
        {
            return new Ak47();
        }
    }
}
