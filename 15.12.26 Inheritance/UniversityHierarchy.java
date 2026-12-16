
class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution object is created");
    }

    void cleanup() {
        System.out.println("Institution object is cleaned up");
    }
}

class College extends Institution {
    String affiliatedUniversity;
    int numberOfDepartments;

    College(String name, String location,
            String affiliatedUniversity, int numberOfDepartments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;

        System.out.println("College object is created");
    }

    void cleanup() {
        System.out.println("College object is cleaned up");
        super.cleanup();
    }
}

class Department extends College {
    String departmentName;
    String hod;

    Department(String name, String location,
               String affiliatedUniversity, int numberOfDepartments,
               String departmentName, String hod) {

        super(name, location, affiliatedUniversity, numberOfDepartments);

        this.departmentName = departmentName;
        this.hod = hod;

        System.out.println("Department object is created");
    }

    void cleanup() {
        System.out.println("Department object is cleaned up");
        super.cleanup();
    }
}

public class UniversityHierarchy {
    public static void main(String[] args) {

        System.out.println("Creating Department Object:");

        Department d1 = new Department(
            "Hindusthan College",
            "Coimbatore",
            "Anna University",
            10,
            "Information Technology",
            "Dr. Kumar"
        );

        System.out.println("\nCleaning Up Objects:");

        d1.cleanup();
    }
}

