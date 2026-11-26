package Zadanie11;

import java.util.ArrayList;
import java.util.List;

public class Staff {
    private List<Employee> employees = new ArrayList<>();

    public void hire(Employee employee) {
        employees.add(employee);
    }

    public List<Employee> getAll(){
        return List.copyOf(employees);
    }
}
