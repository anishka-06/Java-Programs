
class Vehicle {

    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("----------------------");
    }

    static void showTotalVehicles() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equals(v2.vehicleType);
    }
}

public class VehicleRental {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN38AB1234", "Car");
        Vehicle v2 = new Vehicle("TN38CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN38EF9012", "Car");
        Vehicle v4 = new Vehicle("TN38GH3456", "Van");

        System.out.println("VEHICLE DETAILS");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        Vehicle.showTotalVehicles();

        System.out.println("\nCATEGORY COMPARISON");

        System.out.println("Vehicle 1 and Vehicle 2: "
                + Vehicle.compareCategory(v1, v2));

        System.out.println("Vehicle 1 and Vehicle 3: "
                + Vehicle.compareCategory(v1, v3));
    }
}
