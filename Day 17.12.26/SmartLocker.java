
class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String result = "";

        if (has(current, ENTER))
            result += "ENTER";

        if (has(current, LOCK))
            result += (result.isEmpty() ? "" : "|") + "LOCK";

        if (has(current, GUEST))
            result += (result.isEmpty() ? "" : "|") + "GUEST";

        if (has(current, FREEZE))
            result += (result.isEmpty() ? "" : "|") + "FREEZE";

        return result.isEmpty() ? "NONE" : result;
    }
}


// Q2: Safe Money Calculator
class Billing {

    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long whole = Long.parseLong(parts[0]);
        long fraction = 0;

        if (parts.length > 1) {
            String decimal = parts[1];

            if (decimal.length() == 1)
                decimal += "0";

            fraction = Long.parseLong(decimal);
        }

        return whole * 100 + fraction;
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        return String.format("Rs. %d.%02d",
                paise / 100, paise % 100);
    }
}


// Q3: Overflow Detector
class SafeMath {

    static long add(int a, int b) {
        return (long) a + b;
    }

    static long multiply(int a, int b) {
        return (long) a * b;
    }

    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException(
                "Overflow: " + value + " cannot fit in byte");
        }

        return (byte) value;
    }
}


// Main Class
public class SmartLocker {

    public static void main(String[] args) {

        // Q1: Smart Locker Permissions
        System.out.println("===== Q1 SMART LOCKER =====");

        int permission = 0;

        permission = Permissions.grant(permission, Permissions.ENTER);
        permission = Permissions.grant(permission, Permissions.GUEST);
        System.out.println("After Grant: " +
                Permissions.describe(permission));

        permission = Permissions.toggle(permission, Permissions.LOCK);
        System.out.println("After Toggle: " +
                Permissions.describe(permission));

        permission = Permissions.revoke(permission, Permissions.ENTER);
        System.out.println("After Revoke: " +
                Permissions.describe(permission));


        // Q2: Safe Money Calculator
        System.out.println("\n===== Q2 SAFE MONEY =====");

        long a = Billing.toPaise("0.10");
        long b = Billing.toPaise("0.20");

        System.out.println("0.10 + 0.20 = " +
                Billing.format(a + b));

        long item1 = Billing.toPaise("100.00");
        long item2 = Billing.toPaise("200.00");
        long item3 = Billing.toPaise("300.00");

        long total = item1 + item2 + item3;

        System.out.println("Original Total: " +
                Billing.format(total));

        long discounted = Billing.applyDiscount(total, 12);

        System.out.println("After 12% Discount: " +
                Billing.format(discounted));

        long finalBill = Billing.addGst(discounted, 18);

        System.out.println("After 18% GST: " +
                Billing.format(finalBill));


        // Q3: Overflow Detector
        System.out.println("\n===== Q3 SAFE MATH =====");

        System.out.println("MAX_VALUE + 1 = " +
                SafeMath.add(Integer.MAX_VALUE, 1));

        System.out.println("100000 * 100000 = " +
                SafeMath.multiply(100000, 100000));

        try {
            System.out.println("To Byte: " +
                    SafeMath.toByte(200));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
