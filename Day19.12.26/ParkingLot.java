
class Vehicle {
    String plate;
    String type;
    String ownerName;

    Vehicle(String plate) {
        this(plate, "Car");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    // Copy constructor
    Vehicle(Vehicle other) {
        this(other.plate, other.type, other.ownerName);
    }

    void display() {
        System.out.println(plate + " | " + type + " | " + ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    Vehicle vehicle;
    int extras;
    long durationMinutes;

    ParkingTicket(Vehicle vehicle, int extras) {
        this.vehicle = vehicle;
        this.extras = extras;
    }

    // Rate selection using ternary operator.
    long getHourlyRatePaise() {
        return vehicle.type.equalsIgnoreCase("Bike") ? 2000L :
               vehicle.type.equalsIgnoreCase("Truck") ? 8000L :
               vehicle.type.equalsIgnoreCase("EV") ? 4000L : 5000L;
    }

    // Core fee calculation in paise.
    long calculateBaseFee(long minutes) {

        if (minutes < 0) {
            throw new IllegalArgumentException("Invalid duration");
        }

        // Round parking time up to the next complete hour.
        long hours = (minutes + 59) / 60;

        long fee = hours * getHourlyRatePaise();

        // Extras checked using bitwise AND.
        if ((extras & VALET) != 0) {
            fee += 10000L;
        }

        if ((extras & COVERED) != 0) {
            fee += 5000L;
        }

        if ((extras & EV_CHARGING) != 0) {
            fee += 15000L;
        }

        return fee;
    }

    // Convert paise to readable rupees.
    void displayFee(long feePaise) {
        System.out.printf("Parking fee: Rs.%d.%02d%n",
                feePaise / 100, feePaise % 100);
    }

    // Overload 1: hours
    long calculateFee(int hours) {
        System.out.println("Fee calculated using int hours");
        durationMinutes = hours * 60L;
        return calculateBaseFee(durationMinutes);
    }

    // Overload 2: minutes
    long calculateFee(long minutes) {
        System.out.println("Fee calculated using long minutes");
        durationMinutes = minutes;
        return calculateBaseFee(minutes);
    }

    // Overload 3: entry and exit timestamps in milliseconds.
    long calculateFee(long entryTime, long exitTime) {
        System.out.println("Fee calculated using entry and exit times");

        long elapsedMilliseconds = exitTime - entryTime;
        long minutes = (elapsedMilliseconds + 59999L) / 60000L;

        durationMinutes = minutes;
        return calculateBaseFee(minutes);
    }

    // Overload 4: discount code for the stored duration.
    long calculateFee(String discountCode) {
        System.out.println("Fee calculated using discount code");

        long fee = calculateBaseFee(durationMinutes);

        if ("SAVE10".equalsIgnoreCase(discountCode)) {
            // 10% discount, rounded to the nearest paise.
            fee = (fee * 90L + 50L) / 100L;
        }

        return fee;
    }
}

public class ParkingLot {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AA1111");
        Vehicle v2 = new Vehicle("TN02BB2222", "Bike");
        Vehicle v3 = new Vehicle("TN03CC3333", "Truck", "Ravi");
        Vehicle v4 = new Vehicle("TN04DD4444", "EV", "Anishka");

        // Copy constructor
        Vehicle v5 = new Vehicle(v4);
        v5.plate = "TN05EE5555";

        System.out.println("Vehicle details:");
        v1.display();
        v2.display();
        v3.display();
        v4.display();
        v5.display();

        System.out.println("\nParking fees:");

        ParkingTicket t1 = new ParkingTicket(v1, 0);
        t1.displayFee(t1.calculateFee(2));

        ParkingTicket t2 = new ParkingTicket(v2, ParkingTicket.VALET);
        t2.displayFee(t2.calculateFee(90L));

        ParkingTicket t3 = new ParkingTicket(v3, ParkingTicket.COVERED);
        t3.displayFee(t3.calculateFee(3));

        ParkingTicket t4 = new ParkingTicket(v4,
                ParkingTicket.COVERED | ParkingTicket.EV_CHARGING);

        // Entry and exit time example: 2 hours.
        long entry = 1000000L;
        long exit = entry + 2L * 60L * 60L * 1000L;
        t4.calculateFee(entry, exit);
        t4.displayFee(t4.calculateFee("SAVE10"));

        ParkingTicket t5 = new ParkingTicket(v5, ParkingTicket.VALET);
        t5.displayFee(t5.calculateFee(45L));
    }
}
