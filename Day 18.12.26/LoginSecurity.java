
class User {

    String username;
    int attempts;
    boolean locked;

    static int MAX_ATTEMPTS;

    // Load security policy
    static {
        MAX_ATTEMPTS = 3;
        System.out.println("Security Policy Loaded!");
        System.out.println("Maximum Attempts: " + MAX_ATTEMPTS);
    }

    User(String username) {
        this.username = username;
        this.attempts = 0;
        this.locked = false;
    }

    void login(boolean correctPassword) {

        if (!isEligible(this)) {
            System.out.println(username + " account is locked!");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " Login Successful!");
            attempts = 0;
        } else {
            attempts++;

            System.out.println(username + " Incorrect Password!");
            System.out.println("Attempts: " + attempts);

            if (attempts >= MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + " Account Locked!");
            }
        }
    }

    static boolean isEligible(User user) {
        return !user.locked && user.attempts < MAX_ATTEMPTS;
    }

    void display() {
        System.out.println("Username: " + username);
        System.out.println("Attempts: " + attempts);
        System.out.println("Locked: " + locked);
        System.out.println("----------------------");
    }
}

public class LoginSecurity {

    public static void main(String[] args) {

        User u1 = new User("Anu");
        User u2 = new User("Priya");
        User u3 = new User("Riya");

        System.out.println("\nLOGIN PROCESS");

        // Successful login
        u1.login(true);

        // Incorrect password
        u2.login(false);
        u2.login(false);

        // Third incorrect attempt locks account
        u2.login(false);

        // Trying again after locking
        u2.login(true);

        // Another user
        u3.login(false);
        u3.login(true);

        System.out.println("\nUSER DETAILS");

        u1.display();
        u2.display();
        u3.display();

        System.out.println("Anu Eligible: " + User.isEligible(u1));
        System.out.println("Priya Eligible: " + User.isEligible(u2));
        System.out.println("Riya Eligible: " + User.isEligible(u3));
    }
}
