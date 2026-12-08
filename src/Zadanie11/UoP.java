package Zadanie11;

public class UoP extends Employee implements Pay, Vacation  {
    public UoP(String lastName, int id, String firstName) {
        super(lastName, id, firstName);
    }


    public void pay() {
        System.out.println("Wynagrodzenie:200");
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
    @Override
    public void vac() {
        System.out.println("10dni");
    }
}
