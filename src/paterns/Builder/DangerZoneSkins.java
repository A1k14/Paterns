package paterns.Builder;

public class DangerZoneSkins implements SkinsBuilder {

    private skins skins;


    public DangerZoneSkins() {
        skins  = new skins();
    }
    @Override
    public void buildAk47() {
        skins.setAk57("blue ak47, ");
    }

    @Override
    public void buildglock(){
        skins.setGlock("blue glock, ");
    }

    @Override
    public void buildM4a4() {
        skins.setM4a4("blue m4a4. ");
    }

    @Override
    public skins getSkins() {
        return skins;
    }

}
