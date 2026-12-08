package Zadanie11;

public class Volontear  extends Employee {
    public Volontear(String lastName, int id, String firstName) {
        super(lastName, id, firstName);
    }

    @Override
    public void generateReport() {
        System.out.println("Raport:" + firstName + "," + lastName + "," + id);
        System.out.println("brak wynagrodzenia:volontariusz");
    }
}
