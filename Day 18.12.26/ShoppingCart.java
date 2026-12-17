
class Customer {

    String name;
    int cartProducts;

    static int totalProducts = 0;

    Customer(String name) {
        this.name = name;
        this.cartProducts = 0;
    }

    void addProduct(int quantity) {
        cartProducts += quantity;
        totalProducts += quantity;
    }

    void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Cart Products: " + cartProducts);
        System.out.println("------------------");
    }

    static void showTotalProducts() {
        System.out.println("Total Products in All Carts: "
                + totalProducts);
    }
}

public class ShoppingCart {

    public static void main(String[] args) {

        Customer c1 = new Customer("Anu");
        Customer c2 = new Customer("Priya");
        Customer c3 = new Customer("Riya");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        System.out.println("SHOPPING CART DETAILS");

        c1.display();
        c2.display();
        c3.display();

        Customer.showTotalProducts();
    }
}
