
public class SafeMath {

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

    public static void main(String[] args) {

        System.out.println("MAX_VALUE + 1 = "
                + add(Integer.MAX_VALUE, 1));

        System.out.println("100000 * 100000 = "
                + multiply(100000, 100000));

        try {
            System.out.println("To Byte: " + toByte(200));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
