package Zadanie11;

public class UoP extends Employee {
    public UoP(String lastName, int id, String firstName) {
        super(lastName, id, firstName);
    }


    public void pay() {
        System.out.println("Wynagrodzenie:");
    }

    public void pit() {
        System.out.println("PIT-11");
    }

    public void vacation() {
        System.out.println("urlop");
    }

    @Override
    public void generateReport() {
        System.out.println("Raport:" + firstName + "," + lastName + "," + id);
        pay();
        vacation();
        pit();
    }
}
