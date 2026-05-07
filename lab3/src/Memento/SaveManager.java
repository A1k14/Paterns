package Memento;

import java.util.Stack;

public class SaveManager {
    private Stack<ProgressSnapshot> history = new Stack<>();

    public void save(ProgressSnapshot snapshot) {
        history.push(snapshot);
    }

    public ProgressSnapshot undo() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }
}
