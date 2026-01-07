
class Employee {
    void display(int id, String name) {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

class Manager extends Employee {
    double salary;

    void setSalary(double s) {
        salary = s;
    }
    void show() {
        System.out.println("Salary: " + salary);
    }
}
public class EmployeeExample {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.display(101, "Ram");
        m.setSalary(50000);
        m.show();
    }
}
