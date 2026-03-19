package paterns.Builder;

public class skins {
    String ak47;
    String glock;
    String m4a4;

    public String getAk57(){
        return ak47;
    }
    public void setAk57(String ak47){
        this.ak47 = ak47;
    }
    public String getGlock(){
        return glock;
    }
    public void setGlock(String glock){
        this.glock = glock;
    }
    public String getM4a4(){
        return m4a4;
    }
    public void setM4a4(String m4a4){
        this.m4a4 = m4a4;
    }

    @Override
    public String toString(){
        return  ak47 +  glock + m4a4;
    }
}
