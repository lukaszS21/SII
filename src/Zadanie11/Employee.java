package Zadanie11;

public abstract class Employee implements Person {
    protected final String lastName;
    protected final int id;
    protected final String firstName;

    public Employee(String lastName, int id, String firstName) {
        this.lastName = lastName;
        this.id = id;
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public abstract void generateReport();


}
