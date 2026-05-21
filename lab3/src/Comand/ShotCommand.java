package Comand;

public class ShotCommand implements Command{
    private Shot shot;

    public ShotCommand(Shot shot){
        this.shot = shot;
    }

    @Override
    public void execute()
    {
        shot.Shoting();
    }
}
