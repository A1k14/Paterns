package paterns.AbstractFactory;

public class AbstactGuns {
    public static SpeciesGuns createSpeciesGuns(String type) {
        if ("TSite".equals(type)) {
            return new TSiteWeapons();
        }
        else
        {
            return new CTSiteWeapons();
        }
    }
}
