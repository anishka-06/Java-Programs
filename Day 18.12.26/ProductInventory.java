
class Product {

    int productId;
    String name;
    double price;

    static double taxPercentage;

    // Static block
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory System Initialized!");
    }

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: Rs. " + price);
        System.out.println("Tax: " + taxPercentage + "%");
        System.out.println("Final Price: Rs. "
                + calculateFinalPrice(price));
        System.out.println("----------------------");
    }

    static void changeTax(double tax) {
        taxPercentage = tax;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }
}

public class ProductInventory {

    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 3000);

        System.out.println("\nINITIAL TAX: 18%");

        p1.display();
        p2.display();
        p3.display();

        System.out.println("AFTER TAX REVISION");

        Product.changeTax(12.0);

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Final price for Rs. 10000: "
                + Product.calculateFinalPrice(10000));
    }
}
