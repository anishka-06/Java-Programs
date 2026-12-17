
class Student {

    int studentId;
    String name;

    static int totalStudents = 0;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("------------------");
    }

    static void showTotal() {
        System.out.println("Total Registrations: " + totalStudents);
    }
}

public class University {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Anu");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Riya");
        Student s4 = new Student(104, "Divya");

        System.out.println("STUDENT DETAILS");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.showTotal();
    }
}
