
class Employee {

    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int totalEmployees = 0;

    Employee(String name, double salary) {

        this.employeeId = nextId++;
        this.name = name;
        this.salary = salary;

        totalEmployees++;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("------------------");
    }

    static void showTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }
}

public class EmployeePayroll {

    public static void main(String[] args) {

        Employee e1 = new Employee("Anu", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Riya", 35000);
        Employee e4 = new Employee("Divya", 40000);
        Employee e5 = new Employee("Kavi", 45000);

        System.out.println("EMPLOYEE PAYROLL DETAILS");

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.showTotalEmployees();
    }
}
