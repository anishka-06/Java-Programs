
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // 1. Constructor with rollNo and name
    Student(int rollNo, String name) {
        this(rollNo, name, "General");
    }

    // 2. Constructor with rollNo, name and course
    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    // 3. Constructor with rollNo, name, course and fees
    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees,
             rollNo + "@student.com");
    }

    // 4. Constructor with all five fields
    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Copy constructor
    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    // Display method
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        // Creating five students using different constructors
        Student s1 = new Student(101, "Anu");

        Student s2 = new Student(102, "Priya", "Java");

        Student s3 = new Student(103, "Riya",
                                 "Python", 45000.0);

        Student s4 = new Student(104, "Divya",
                                 "AI", 60000.0,
                                 "divya@gmail.com");

        Student s5 = new Student(s4);

        System.out.println("===== STUDENT RECORDS =====");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        // Change original after copying
        System.out.println("===== COPY CONSTRUCTOR TEST =====");

        s4.name = "Changed Name";

        System.out.println("Original Student:");
        s4.display();

        System.out.println("Copied Student:");
        s5.display();
    }
}
