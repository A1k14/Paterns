package paterns.Prototype;

import java.util.Objects;

public class TSkinsUser implements Prototype {
    public final String GunsPosision;
    public final int hitbox;

    public TSkinsUser(String GunsPosision, int hitbox) {
        this.hitbox = hitbox;
        this.GunsPosision = GunsPosision;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TSkinsUser tSkinsUser = (TSkinsUser) o;
        return hitbox == tSkinsUser.hitbox && Objects.equals(GunsPosision, tSkinsUser.GunsPosision);
    }


    @Override
    public int hashCode() {
        return Objects.hash(GunsPosision, hitbox);
    }
    @Override
    public Prototype doClone() {
        return new TSkinsUser(GunsPosision, hitbox);
    }


}
