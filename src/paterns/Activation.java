package paterns;

import paterns.AbstractFactory.AbstactGuns;
import paterns.AbstractFactory.Guns;
import paterns.AbstractFactory.SpeciesGuns;
import paterns.Builder.DangerZoneSkins;
import paterns.Builder.SkinsBuilder;
import paterns.Builder.SkinsDirector;
import paterns.Builder.skins;
import paterns.Factory.Player;
import paterns.Factory.SiteFactory;
import paterns.Factory.SiteType;
import paterns.Factory_method.BuyMenuFactory;
import paterns.Factory_method.Weapon;
import paterns.Prototype.TSkinsUser;
import paterns.SingleTone.Dust2;

public class Activation {
    public static void main(String[] args) {
        System.out.println("--- SingleTone ---");
        System.out.println();
        Dust2 dust2 = Dust2.getInstance();
        System.out.println(dust2.hashCode());
        Dust2 dust21 = Dust2.getInstance();
        System.out.println(dust21.hashCode());
        dust2.PlayerLoads();
        System.out.println();

        System.out.println("--- Site Factory ---");
        System.out.println();
        Player TSite = SiteFactory.GetTakenSite(SiteType.Terorist);
        Player CTSite = SiteFactory.GetTakenSite(SiteType.CounterTerorist);
        System.out.println(TSite.TakeSite());
        System.out.println(CTSite.TakeSite());
        System.out.println();

        System.out.println("--- Guns abstact factory ---");
        System.out.println();
        SpeciesGuns speciesGuns1 = AbstactGuns.createSpeciesGuns("TSite");
        SpeciesGuns speciesGuns2 = AbstactGuns.createSpeciesGuns("CTsite");
        Guns guns1 = speciesGuns2.getGuns("usp");
        System.out.println(guns1.equipGuns());
        Guns guns2 = speciesGuns2.getGuns("m4a4");
        System.out.println(guns2.equipGuns());
        Guns guns3 = speciesGuns1.getGuns("Ak47");
        System.out.println(guns3.equipGuns());
        Guns guns4 = speciesGuns1.getGuns("glock");
        System.out.println(guns4.equipGuns());
        System.out.println();

        System.out.println("--- Skins builder---");
        System.out.println();
        SkinsBuilder skinsBuilder = new DangerZoneSkins();
        SkinsDirector SkinsDirector = new SkinsDirector(skinsBuilder);
        SkinsDirector.getSkinsBuilder();
        skins skins = SkinsDirector.getskins();
        System.out.println("Danger zone skins: " + skins );

        SkinsBuilder skinsBuilder1 = new DangerZoneSkins();
        SkinsDirector SkinsDirector1 = new SkinsDirector(skinsBuilder1);
        SkinsDirector1.getSkinsBuilder();
        skins skins1 = SkinsDirector.getskins();
        System.out.println("Train2021 skins: " + skins1 );

        System.out.println("--- Prototype ----");
        TSkinsUser tSkinsUser = new TSkinsUser("front", 123);
        TSkinsUser tSkinsUserClone = (TSkinsUser) tSkinsUser.doClone();
        if (tSkinsUserClone != tSkinsUser) {
            System.out.println("Objects are not the same!");
        }
        if (tSkinsUser.equals(tSkinsUserClone)) {
            System.out.println("Objects are identical!");
        }

        System.out.println();


        System.out.println("---Factory method----");
        Weapon tWeapon = BuyMenuFactory.buyWeapon("AK47");
        tWeapon.shoot();
        Weapon sniperWeapon = BuyMenuFactory.buyWeapon("AWP");
        sniperWeapon.shoot();



    }

}
