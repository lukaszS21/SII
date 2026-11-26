package Zadanie11;

public class Intern extends Employee {
    public Intern(String lastName, int id, String firstName) {
        super(lastName, id, firstName);
    }

    public void pay() {
        System.out.println("Wynagrodzenie:");
    }

    @Override
    public void generateReport() {
        System.out.println("Raport:" + firstName + "," + lastName + "," + id);
        pay();
    }
}
