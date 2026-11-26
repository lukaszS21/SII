package Zadanie11;

import java.util.List;

public class Main {
    public static void main(String[] args) {
     Staff staff=new Staff();
     staff.hire(new B2B("Jan",1,"Kowalski"));
     staff.hire(new UoP("Jan2",2,"Kowalski2"));

     List<Employee> employees=staff.getAll();
     for (Employee e:employees){
         e.generateReport();
     }

    }
}