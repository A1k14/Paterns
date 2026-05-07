package State;

public class GameCharacter {
    private State state;

    public GameCharacter() {
        this.state = new IdleState();
    }

    public void setState(State state) {
        this.state = state;
    }

    public void applyState() {
        state.handle(this);
    }
}
