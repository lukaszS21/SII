package Zadanie11;

import java.util.List;

public class B2B extends Employee{
    public B2B(String lastName, int id, String firstName) {
        super(lastName, id, firstName);
    }
    public void pay(){
        System.out.println("Wynagrodzenie:");
    }

    public void paymentType(){
        System.out.println("Faktura");
    }

    @Override
    public void generateReport() {
        System.out.println("Raport:" + firstName + "," + lastName + "," + id);
        pay();
        paymentType();
    }
}
