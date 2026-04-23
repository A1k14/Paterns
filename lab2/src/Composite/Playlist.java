package Composite;

import java.util.ArrayList;
import java.util.List;

public class Playlist implements MusicComponent {
    private final String name;
    private List<MusicComponent> items = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    @Override
    public void add(MusicComponent component) {
        items.add(component);
    }

    @Override
    public void show() {
        System.out.println("Playlist: " + name);

        for (MusicComponent item : items) {
            item.show();
        }
    }
}
