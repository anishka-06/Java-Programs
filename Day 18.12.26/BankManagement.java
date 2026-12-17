
class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("------------------");
    }

    static void changeInterestRate(double rate) {
        interestRate = rate;
    }

    static double calculateInterest(double balance) {
        return balance * interestRate / 100;
    }
}

public class BankManagement {

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(1001, 50000);
        BankAccount a2 = new BankAccount(1002, 75000);
        BankAccount a3 = new BankAccount(1003, 100000);

        System.out.println("INITIAL INTEREST RATE: 6%");

        a1.display();
        a2.display();

        System.out.println("Interest for Account 1001: "
                + BankAccount.calculateInterest(a1.balance));

        System.out.println("\nAFTER RATE REVISION");

        BankAccount.changeInterestRate(8.0);

        a1.display();
        a2.display();
        a3.display();

        System.out.println("Interest for Account 1001: "
                + BankAccount.calculateInterest(a1.balance));

        System.out.println("Interest for Account 1002: "
                + BankAccount.calculateInterest(a2.balance));
    }
}
