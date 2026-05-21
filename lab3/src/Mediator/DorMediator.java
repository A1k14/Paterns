package Mediator;

import java.util.ArrayList;
import java.util.List;

public class DorMediator {

    List<Dors> DorList = new ArrayList<>();

    public DorMediator(List<Dors> DorList){
        this.DorList = DorList;
    }

    public void TurnOnDors(){
        for(Dors dor : DorList){
            if (dor == Dors.dorA)
            {
                Dor d1 = new dorA();
                d1.open();
            } else if (dor == Dors.dorB) {
                Dor D2 = new dorB();
                D2.open();
            }
            else if (dor == Dors.dorC) {
                Dor D3 = new dorC();
                D3.open();
            }
        }
    }
}
