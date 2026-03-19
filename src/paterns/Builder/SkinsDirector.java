package paterns.Builder;

public class SkinsDirector {
    private SkinsBuilder SkinsBuilder = null;

    public SkinsDirector(SkinsBuilder skinsBuilder) {
        this.SkinsBuilder = skinsBuilder;
    }

    public void getSkinsBuilder(){
        SkinsBuilder.buildAk47();
        SkinsBuilder.buildglock();
        SkinsBuilder.buildM4a4();
    }

    public skins getskins() {
        return SkinsBuilder.getSkins();
    }
}
