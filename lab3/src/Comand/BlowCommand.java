package Comand;

public class BlowCommand implements Command{

    private Blow blow;

    public BlowCommand(Blow blow){
        this.blow = blow;
    }

    @Override
    public void execute() {
        blow.Blowing();
    }
}
