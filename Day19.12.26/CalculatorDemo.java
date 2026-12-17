
class Calculator {

    int add(int a, int b) {
        System.out.println("add(int, int) selected");
        return a + b;
    }

    double add(double a, double b) {
        System.out.println("add(double, double) selected");
        return a + b;
    }

    double add(int a, double b) {
        System.out.println("add(int, double) selected");
        return a + b;
    }

    int add(int a, int b, int c) {
        System.out.println("add(int, int, int) selected");
        return a + b + c;
    }

    int add(int... values) {
        System.out.println("add(int...) selected");
        int sum = 0;
        for (int n : values) {
            sum += n;
        }
        return sum;
    }

    double area(double radius) {
        System.out.println("Circle area selected");
        return 3.14 * radius * radius;
    }

    double area(double length, double width) {
        System.out.println("Rectangle area selected");
        return length * width;
    }

    double area(double base, double height, boolean triangle) {
        System.out.println("Triangle area selected");
        return 0.5 * base * height;
    }
}

public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("Result: " + c.add(5, 10));
        System.out.println("Result: " + c.add(5.5, 10.5));
        System.out.println("Result: " + c.add(5, 10.5));
        System.out.println("Result: " + c.add(1, 2, 3));

        System.out.println("Result: " + c.add(1, 2, 3, 4));

        // 10L is long. It widens to double.
        // add(int, double) is selected.
        System.out.println("Result: " + c.add(5, 10L));

        // 'a' is char. It widens to int.
        // add(int, int) is selected.
        System.out.println("Result: " + c.add('a', 1));

        // No arguments: only the varargs method is applicable.
        System.out.println("Result: " + c.add());

        System.out.println("Circle: " + c.area(5));
        System.out.println("Rectangle: " + c.area(5, 4));
        System.out.println("Triangle: " + c.area(5, 4, true));
    }
}

