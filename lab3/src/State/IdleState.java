package State;

public class IdleState implements State {
    @Override
    public void handle(GameCharacter character) {
        System.out.println("Character is idling... Nothing to do.");
    }
}
