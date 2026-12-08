package Zadanie11;

import java.util.List;

public class PayRoll {
    public PayRoll() {
    }

    public void payAll(List<Pay> employees){
        for(Pay e: employees)
        {
            System.out.print(e.getFirstName() + " " + e.getLastName() + " (" + e.getId() + ") ");
           e.pay();
        }
    }
}
