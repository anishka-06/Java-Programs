
class Account {
    String name;
    double balance;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // Main method containing the actual transfer logic.
    void transfer(double amount, Account to, String remark) {

        if (to == null || amount <= 0) {
            System.out.println("Invalid transfer");
            return;
        }

        if (balance < amount) {
            System.out.println("Insufficient balance for " + name);
            return;
        }

        balance -= amount;
        to.balance += amount;

        System.out.println("Transaction: " + name + " -> " +
                to.name + " | Rs." + amount + " | " + remark);
    }

    // Shorter version calls the full method.
    void transfer(double amount, Account to) {
        transfer(amount, to, "Normal transfer");
    }

    // Shorter version calls the full method.
    void transfer(double amount, Account to, boolean notifyBySms) {
        String remark = notifyBySms
                ? "Transfer with SMS notification"
                : "Transfer without SMS notification";

        transfer(amount, to, remark);
    }

    // Different parameter order; delegates to the full method.
    void transfer(Account to, double amount) {
        transfer(amount, to, "Transfer using receiver-first format");
    }

    void showBalance() {
        System.out.println(name + " balance: Rs." + balance);
    }
}

public class BankingTransactions {
    public static void main(String[] args) {

        Account acc1 = new Account("Anishka", 5000);
        Account acc2 = new Account("Priya", 2000);

        acc1.transfer(1000, acc2);
        acc1.transfer(500, acc2, "College fee payment");
        acc2.transfer(200, acc1, true);

        // transfer(100, acc1) selects transfer(double, Account).
        // transfer(acc1, 100) selects transfer(Account, double).
        // Both work, but having the same information in different
        // parameter orders can confuse API users.

        acc2.transfer(acc1, 100);

        System.out.println("\nFinal balances:");
        acc1.showBalance();
        acc2.showBalance();
    }
}
