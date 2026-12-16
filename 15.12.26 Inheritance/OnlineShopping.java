
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    // Adds 18% GST to the original product price
    double finalPrice() {
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount = 5000;

    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery) {

        super(id, name, price, warrantyMonths, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
    }

    // Applies exchange discount after adding GST
    double finalPrice() {
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Original Price: " + price);
        System.out.println("Warranty: " + warrantyMonths + " months");
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Exchange Discount: " + exchangeDiscount);
        System.out.println("Final Price: " + finalPrice());
    }
}

public class OnlineShopping {
    public static void main(String[] args) {

        Smartphone s1 = new Smartphone(
            101, "Smartphone", 50000,
            12, "Samsung", 8, 256, 5000
        );

        s1.display();
    }
}

