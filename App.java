import java.util.ArrayList;

class Employee {
    int id;
    String name;
    String department;

    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("-------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", "IT Support"));
        employees.add(new Employee(102, "Priya", "Database"));
        employees.add(new Employee(103, "Amit", "Production Support"));

        System.out.println("Employee Details");

        for (Employee emp : employees) {
            emp.display();
        }
    }
}