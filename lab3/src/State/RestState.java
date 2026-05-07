package State;

public class RestState implements State {
    @Override
    public void handle(GameCharacter character) {
        System.out.println("Character is resting... Recovering health.");
    }
}
