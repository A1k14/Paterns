package Composite;

public class Song implements MusicComponent {
    private final String name;

    public Song(String name) {
        this.name = name;
    }

    @Override
    public void show() {
        System.out.println("Song: " + name);
    }

    @Override
    public void add(MusicComponent component) {
    }
}
