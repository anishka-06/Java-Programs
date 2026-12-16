
class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle default constructor");
    }

    // Parameterized constructor
    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
        System.out.println("Vehicle parameterized constructor");
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
        System.out.println("Vehicle copy constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();
        System.out.println("Car default constructor");
    }

    // Parameterized constructor
    Car(String registrationNumber, String brand,
        double rentPerDay, int seats, boolean ac) {

        super(registrationNumber, brand, rentPerDay);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car parameterized constructor");
    }

    // Copy constructor
    Car(Car c) {
        super(c);
        this.seats = c.seats;
        this.ac = c.ac;
        System.out.println("Car copy constructor");
    }

    // Calculate rent
    double calculateRent(int n) {
        double total = rentPerDay * n;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    void display(int n) {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(n));
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        System.out.println("1. Fully Specified Car:");
        Car c1 = new Car("TN38AB1234", "Honda", 2000, 5, true);
        c1.display(3);

        System.out.println("\n2. Placeholder Car:");
        Car c2 = new Car();
        c2.display(2);

        System.out.println("\n3. Cloned Car:");
        Car c3 = new Car(c1);
        c3.display(2);
    }
}

/*
Answer:
When a Car object is created, the Vehicle constructor runs first.
This happens because Car extends Vehicle.
The super() constructor call initializes the parent class
before the child class constructor executes.
*/
