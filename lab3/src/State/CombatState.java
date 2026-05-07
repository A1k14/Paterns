package State;

public class CombatState implements State {
    @Override
    public void handle(GameCharacter character) {
        System.out.println("Character is in combat! Attacking enemies!");
    }
}
