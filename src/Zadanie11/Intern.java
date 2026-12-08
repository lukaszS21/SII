package Zadanie11;

public class Intern extends Employee implements Pay  {
    public Intern(String lastName, int id, String firstName) {
        super(lastName, id, firstName);
    }

    public void pay() {
        System.out.println("Wynagrodzenie:10");
    }

    @Override
    public void generateReport() {

        pay();
    }
}
