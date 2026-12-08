package Zadanie11;

public class B2B extends Employee implements Pay{

    public B2B(String lastName, int id, String firstName) {
        super(lastName, id, firstName);
    }

    public void pay(){
        System.out.println("Wynagrodzenie:10000 ");
    }

    public void paymentType(){
        System.out.println("Faktura");
    }

    @Override
    public void generateReport() {
        pay();
        paymentType();
    }
}
