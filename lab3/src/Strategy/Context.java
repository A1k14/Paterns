package Strategy;

public class Context {
    private NPC npc;
    private String doINF;

    public Context(NPC npc, String doINF) {
        this.npc = npc;
        this.doINF = doINF;
    }

    public void setNPC(NPC npc) {
        this.npc = npc;
    }

    public String getDoINF() {
        return doINF;
    }

    public String finallydosmt() {
        npc.doSMTH();
        return "!";
    }
}
