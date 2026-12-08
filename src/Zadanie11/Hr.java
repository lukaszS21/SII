package Zadanie11;

import java.util.List;

public class Hr {
    public void printVac(List<Vacation> vacations) {
        for (Vacation v : vacations) {
            System.out.print(v.getFirstName() + " " + v.getLastName() + " (" + v.getId() + ") ");
            v.vac();
        }
    }
}
