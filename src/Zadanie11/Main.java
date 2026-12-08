package Zadanie11;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Staff staff = new Staff();
        staff.hire(new B2B("Jan", 1, "Kowalski"));
        staff.hire(new UoP("Jan2", 2, "Kowalski2"));
        staff.hire(new Intern("Jan3", 3, "Kowalski3"));
        staff.hire(new Volontear("Jan4", 4, "Kowalski4"));
        List<Pay> pays = staff.getRole(Pay.class);
        List<Vacation> vacations = staff.getRole(Vacation.class);
        Hr hr =new Hr();
        hr.printVac(vacations);
        PayRoll payRoll = new PayRoll();
        payRoll.payAll(pays);
        List<Employee> employees = staff.getAll();


//        for (Employee e : employees) {
//            e.generateReport();
//
//        }

    }
}