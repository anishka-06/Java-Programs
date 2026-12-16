
import java.util.Arrays;

class Event {
    String eventName;

    Event(String eventName) {
        this.eventName = eventName;
    }

    public String toString() {
        return eventName;
    }
}

public class CapacityExpansion {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = {
            new Event("Login"),
            new Event("Payment"),
            new Event("Logout")
        };

        Event[] newQueue = growQueue(events, 6);

        System.out.println("Old Queue: " + Arrays.toString(events));
        System.out.println("New Queue: " + Arrays.toString(newQueue));
    }
}

