
import java.util.ArrayList;

class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
    }

    void payroll() {
        display();
        System.out.println("Total Pay: " + calculatePay());
        System.out.println();
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double consultationFee,
           int patientsSeen) {

        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    double calculatePay() {
        return salary + consultationFee * patientsSeen;
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Patients Seen: " + patientsSeen);
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;
    double nightAllowance = 2000;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + nightAllowance;
        }
        return salary;
    }

    void display() {
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
    }
}

class Technician extends Staff {
    String labName;
    int certifications;
    double bonusPerCertification = 500;

    Technician(int id, String name, double salary,
               String labName, int certifications) {

        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + certifications * bonusPerCertification;
    }

    void display() {
        super.display();
        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
    }
}

public class HospitalStaffManagement {
    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(
            101, "Anu", 50000, "Cardiology", 500, 20
        ));

        staffList.add(new Nurse(
            102, "Priya", 30000, "Night", 5
        ));

        staffList.add(new Technician(
            103, "Divya", 25000, "Blood Lab", 3
        ));

        System.out.println("HOSPITAL PAYROLL REPORT\n");

        for (Staff s : staffList) {
            s.payroll();
        }
    }
}
