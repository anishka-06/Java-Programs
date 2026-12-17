
class Consumer {

    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs. " + calculateBill(units));
        System.out.println("----------------------");
    }

    static void changeRate(double rate) {
        pricePerUnit = rate;
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }
}

public class ElectricityBilling {

    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("INITIAL RATE: Rs. 5.50");

        c1.display();
        c2.display();
        c3.display();

        System.out.println("AFTER RATE REVISION");

        Consumer.changeRate(7.00);

        c1.display();
        c2.display();
        c3.display();

        System.out.println("Bill for 250 units: Rs. "
                + Consumer.calculateBill(250));
    }
}
