package paterns.Factory;

public class SiteFactory {
    public static Player GetTakenSite(SiteType siteType){
        return switch (siteType) {
            case Terorist -> new TeroristSite();
            case CounterTerorist -> new CounterTeroristSite();
        };
    }
}
