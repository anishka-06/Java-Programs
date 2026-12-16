
class Employee {
    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
        System.out.println("Employee default constructor");
    }

    // Parameterized constructor
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        System.out.println("Employee parameterized constructor");
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    // Default constructor
    Manager() {
        super();
        System.out.println("Manager default constructor");
    }

    // Parameterized constructor
    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {
        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
        System.out.println("Manager parameterized constructor");
    }

    void display() {
        super.display();
        System.out.println("Bonus Percentage: " + bonusPercentage);
        System.out.println("Team Size: " + teamSize);

        double bonus = basicSalary * bonusPercentage / 100;
        double totalSalary = basicSalary + bonus;

        System.out.println("Total Salary: " + totalSalary);
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {

        System.out.println("Manager with Full Details:");
        Manager m1 = new Manager(101, "Anu", 50000, 10, 5);
        m1.display();

        System.out.println("\nManager with No Details:");
        Manager m2 = new Manager();
        m2.display();
    }
}
