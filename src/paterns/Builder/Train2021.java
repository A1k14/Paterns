package paterns.Builder;

public class Train2021 implements SkinsBuilder {

    private skins skins;


    public Train2021() {
        skins  = new skins();
    }
    @Override
    public void buildAk47() {
        skins.setAk57("red ak47, ");
    }

    @Override
    public void buildglock(){
        skins.setGlock("red glock, ");
    }

    @Override
    public void buildM4a4() {
        skins.setM4a4("red m4a4. ");
    }

    @Override
    public skins getSkins() {
        return skins;
    }

}
