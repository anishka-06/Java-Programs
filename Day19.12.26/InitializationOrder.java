
class Vehicle {
    static {
        System.out.println("1. Vehicle static block");
    }

    {
        System.out.println("3. Vehicle instance block");
    }

    Vehicle(String name) {
        System.out.println("4. Vehicle constructor: " + name);
        describe(); // Calls the overridden Car method
    }

    void describe() {
        System.out.println("Vehicle description");
    }
}

class Car extends Vehicle {
    static {
        System.out.println("2. Car static block");
    }

    String model = "Sports Car";

    {
        System.out.println("5. Car instance block");
    }

    Car() {
        this(4);
        System.out.println("7. Car no-arg constructor");
    }

    Car(int wheels) {
        super("Generic");
        System.out.println("6. Car parameterized constructor: " + wheels + " wheels");
    }

    @Override
    void describe() {
        System.out.println("Car model: " + model);
    }
}

public class InitializationOrder {
    public static void main(String[] args) {
        System.out.println("--- First object ---");
        new Car();

        System.out.println("\n--- Second object ---");
        new Car();
    }
}
