import Chain.*;
import Comand.*;
import Mediator.DorMediator;
import Mediator.Dors;
import Observation.NewAccountYT;
import Observation.Notifing;
import Observation.object;
import Shablone.buyEgergy;
import Shablone.buyTea;
import Shablone.doShop;
import Strategy.*;
import State.*;
import Iterators.*;
import Memento.*;
import Visitor.*;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Out {
    public static void main(String[] args) {

        System.out.println("Shablone");
        System.out.println();
        doShop doshop = new buyEgergy();
        doshop.getshop();
        doShop doshop1 = new buyTea();
        doshop1.getshop();


        System.out.println();
        System.out.println("Mediator");
        List<Dors> DorList1 = new ArrayList<>();
        DorList1.add(Dors.dorA);
        DorMediator DorMediator = new DorMediator(DorList1);
        DorMediator.TurnOnDors();
        DorList1.add(Dors.dorB);
        DorMediator.TurnOnDors();
        DorList1.clear();
        DorList1.add(Dors.dorC);
        DorMediator.TurnOnDors();


        System.out.println();
        System.out.println("obrervator");
        NewAccountYT techChannel = new NewAccountYT();
        Notifing sub1 = new Notifing("Тарас");
        Notifing sub2 = new Notifing("Андрій");
        techChannel.attach(sub1);
        techChannel.attach(sub2);
        techChannel.publishVideo("Java");

        System.out.println();
        System.out.println("Strategy");
        String doSmt = "I`m walk and see this guy and he ";
        NPC npc1 = new PassiveNPC();
        Context context = new Context(npc1, doSmt);
        System.out.println(context.getDoINF());
        context.finallydosmt();

        NPC npc2 = new AgresiveNPC();
        context.setNPC(npc2);
        System.out.println(context.getDoINF());
        context.finallydosmt();

        NPC npc3 = new FrendlyNPC();
        context.setNPC(npc3);
        System.out.println(context.getDoINF());
        context.finallydosmt();


        System.out.println();
        System.out.println("Chain");
        CircuitBreaker powerStrip = new PowerStrip();
        CircuitBreaker kitchenBreaker = new KitchenBreaker();
        CircuitBreaker mainBreaker = new MainApartmentBreaker();
        CircuitBreaker buildingBreaker = new BuildingBreaker();
        powerStrip.setNext(kitchenBreaker);
        kitchenBreaker.setNext(mainBreaker);
        mainBreaker.setNext(buildingBreaker);
        System.out.println("Стрибок 10");
        powerStrip.handleSurge(10);
        System.out.println("\n Стрибок 25");
        powerStrip.handleSurge(25);
        System.out.println("\n Стрибок 50");
        powerStrip.handleSurge(50);
        System.out.println("\nСтрибок 100");
        powerStrip.handleSurge(100);


        System.out.println();
        System.out.println("Command");
        var blow = new Blow();
        var blowCommand = new BlowCommand(blow);
        var execute1 = new Invoker(blowCommand);
        execute1.invoke();

        var shot = new Shot();
        var shotCommand = new ShotCommand(shot);
        execute1.setCommand(shotCommand);
        execute1.invoke();

        System.out.println();
        System.out.println("State");
        GameCharacter character = new GameCharacter();
        character.applyState();
        character.setState(new CombatState());
        character.applyState();
        character.setState(new RestState());
        character.applyState();

        System.out.println();
        System.out.println("Iterator");
        Inventory inventory = new Inventory();
        inventory.addItem(new Item("Sword"));
        inventory.addItem(new Item("Shield"));
        inventory.addItem(new Item("Potion"));
        Iterators.Iterator it = inventory.getIterator();
        while (it.hasNext()) {
            Item item = (Item) it.next();
            System.out.println("Found item: " + item.getName());
        }

        System.out.println();
        System.out.println("Memento");
        GameProgress progress = new GameProgress();
        SaveManager saveManager = new SaveManager();
        progress.setProgress(1, 100);
        System.out.println("Current: " + progress);
        saveManager.save(progress.save());
        progress.setProgress(2, 50);
        System.out.println("Changed: " + progress);
        progress.restore(saveManager.undo());
        System.out.println("Restored: " + progress);

        System.out.println();
        System.out.println("Visitor");
        List<Equipment> items = new ArrayList<>();
        items.add(new Weapon(10));
        items.add(new Armor(5));
        PowerCalculator calc = new PowerCalculator();
        for (Equipment item : items) {
            item.accept(calc);
        }
        System.out.println("Total equipment power: " + calc.getTotalPower());

    }
}
