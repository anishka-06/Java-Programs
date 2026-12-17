
public class GradeProcessor {

    static void processStudent(String name,
                               int m1, int m2, int m3,
                               double w1, double w2, double w3) {

        double average = (m1 * w1 + m2 * w2 + m3 * w3)
                         / (w1 + w2 + w3);

        // Grade using ternary operator only
        String grade = average >= 90 ? "A" :
                       average >= 75 ? "B" :
                       average >= 60 ? "C" : "F";

        // Count subjects with marks >= 35
        int count = (m1 >= 35 ? 1 : 0)
                  + (m2 >= 35 ? 1 : 0)
                  + (m3 >= 35 ? 1 : 0);

        // Pass condition using && and ||
        boolean pass = average >= 40 &&
                       (m1 >= 35 && m2 >= 35 ||
                        m1 >= 35 && m3 >= 35 ||
                        m2 >= 35 && m3 >= 35);

        System.out.println("\nStudent: " + name);
        System.out.println("Weighted Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Subjects Passed: " + count);
        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {

        System.out.println("===== Q6 GRADE PROCESSOR =====");

        // Weights are 0.4, 0.3 and 0.3

        processStudent("Student 1", 95, 90, 92,
                       0.4, 0.3, 0.3);

        processStudent("Student 2", 80, 75, 70,
                       0.4, 0.3, 0.3);

        processStudent("Student 3", 60, 55, 30,
                       0.4, 0.3, 0.3);

        // Edge case: average >= 40 but only one subject passed
        processStudent("Student 4", 100, 20, 20,
                       0.4, 0.3, 0.3);
    }
}
