import Adapter.OpenRefrigerator;
import Adapter.RefrigeratorAdapter;
import Adapter.kid;
import Composite.Playlist;
import Composite.Song;
import Flyweight.Particle;
import Flyweight.ParticleFactory;
import Flyweight.ParticleType;
import Patern_V2.Prototype.FlamedSword;
import Patern_V2.Prototype.Sword;
import Patern_V2.Prototype.simpleSword;
import Proxy.ImageProxy;
import bridge.BMW;
import bridge.Mers;
import bridge.V1Gen;
import bridge.V2Gen;

import java.awt.*;

public class Run {
    public static void main(String[] args) {
        System.out.println("---Prototype---");
        simpleSword sword = new simpleSword();
        sword.throwintohead();
        sword.injure();
        sword.swing();
        System.out.println("SimpleSword thrown: " + sword.throwintohead() + " injure: " + sword.injure() +  " swing: " + sword.swing());
        Sword sword2 = new FlamedSword(sword);
        sword2.throwintohead();
        sword2.injure();
        sword2.swing();
        System.out.println("FlamedSword throw: " + sword2.throwintohead() + " injure: " + sword2.injure() + " swing: " + sword2.swing());


        System.out.println();
        System.out.println("---Adapter---");
        var kids = new kid(new RefrigeratorAdapter());
        kids.openRefrigerators();

        System.out.println();
        System.out.println("---Bridge---");
        var v1auto = new Mers(new V1Gen());
        v1auto.engine();
        v1auto.turnedoff();
        var v2auto = new BMW(new V2Gen());
        v2auto.engine();
        v2auto.turnedoff();

        System.out.println();
        System.out.println("---Composite---");
        Playlist main = new Playlist("Main Playlist");
        main.add(new Song("Song A"));
        main.add(new Song("Song B"));
        Playlist sub = new Playlist("Sub Playlist");
        sub.add(new Song("Song C"));
        main.add(sub);
        main.show();


        System.out.println();
        System.out.println("---FlyWeight---");
        ParticleType fire = ParticleFactory.getType("red", "circle");
        ParticleType smoke = ParticleFactory.getType("gray", "square");
        Particle p1 = new Particle(10, 20, 5, fire);
        Particle p2 = new Particle(30, 40, 7, fire);
        Particle p3 = new Particle(50, 60, 3, smoke);
        p1.draw();
        p2.draw();
        p3.draw();

        System.out.println();
        System.out.println("---Proxy---");
        var image = new ImageProxy("photo.png");
        image.display();
        image.display();


    }

}
