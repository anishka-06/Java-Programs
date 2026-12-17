
public class TypePromotion {

    // Method overloading to identify data types
    static void showType(int x) {
        System.out.println("Type: int");
    }

    static void showType(float x) {
        System.out.println("Type: float");
    }

    static void showType(double x) {
        System.out.println("Type: double");
    }

    public static void main(String[] args) {

        System.out.println("===== Q5 TYPE PROMOTION LAB =====");

        // 1. byte + byte gives int
        byte a = 10;
        byte b = 20;

        var result1 = a + b;

        System.out.println("\nByte + Byte = " + result1);
        showType(result1);

        // 2. char + int gives int
        char ch = 'A';
        int num = 10;

        var result2 = ch + num;

        System.out.println("\nChar + Int = " + result2);
        showType(result2);

        // 3. Compound assignment truncation
        int x = 10;
        x *= 2.5;

        System.out.println("\nCompound Assignment x *= 2.5");
        System.out.println("Result = " + x);
        showType(x);

        // 4. Integer division
        int p = 10;
        int q = 3;

        var result3 = p / q;

        System.out.println("\nInteger Division = " + result3);
        showType(result3);

        // Floating point division
        double result4 = (double) p / q;

        System.out.println("Floating Division = " + result4);
        showType(result4);

        // 5. int to float precision loss
        int big = 16777217;
        float f = big;

        System.out.println("\nOriginal int = " + big);
        System.out.println("Converted float = " + f);
        showType(f);
    }
}
