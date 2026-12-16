
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    // Parameterized constructor
    SavingsAccount(int accountNumber, String holderName,
                   double balance, double interestRate,
                   double minimumBalance) {

        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Copy constructor
    SavingsAccount(BankAccount account, double interestRate,
                   double minimumBalance) {

        super(account.accountNumber, account.holderName, account.balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Withdraw method
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected: Minimum balance required");
        }
    }

    // Credit interest
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Credited: " + interest);
    }

    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankAccountUpgrade {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(12345, "Anu", 10000);

        // Creating an exact duplicate of existing account details
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("Savings Account Details:");
        s1.display();

        System.out.println("\nWithdrawal 1:");
        s1.withdraw(3000);

        System.out.println("\nWithdrawal 2:");
        s1.withdraw(6000);

        System.out.println("\nAfter Interest:");
        s1.creditInterest();

        s1.display();
    }
}
