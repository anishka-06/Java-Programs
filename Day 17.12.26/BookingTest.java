
import java.util.Arrays;

class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    // Constructor with defensive copy
    Booking(String guestName, int roomNumber,
            String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = Arrays.copyOf(services, services.length);
    }

    // Getter returns a copy
    String[] getServices() {
        return Arrays.copyOf(services, services.length);
    }

    // Copy constructor
    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    // Display method
    void display() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Services: " + Arrays.toString(services));
        System.out.println("----------------------");
    }
}

public class BookingTest {

    public static void main(String[] args) {

        String[] services = {"Spa", "Breakfast", "WiFi"};

        // Create booking
        Booking b1 = new Booking("Anu", 101, services);

        System.out.println("===== ORIGINAL BOOKING =====");
        b1.display();

        // Try changing original array
        services[0] = "Gym";

        System.out.println("After Changing Original Array:");
        b1.display();

        // Try changing getter array
        String[] copiedServices = b1.getServices();

        copiedServices[1] = "Swimming";

        System.out.println("After Changing Getter Array:");
        b1.display();

        // Copy constructor
        Booking b2 = new Booking(b1);

        System.out.println("===== COPIED BOOKING =====");
        b2.display();
    }
}
