package Klu;
public class EmployeeDetails {

    int id;
    String name;
    String department;
    double salary;

    public EmployeeDetails(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + department + " " + salary;
    }
}