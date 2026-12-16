
import java.util.Arrays;

public class FirstDivergentByte {

    static int firstDiffIndex(byte[] primary,
                              byte[] replica) {

        // Returns -1 if both arrays are identical.
        // If one array is a prefix of the other,
        // returns the length of the shorter array.
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40};
        byte[] replica = {10, 20, 99, 40};

        int result = firstDiffIndex(primary, replica);

        System.out.println("First Difference Index: " + result);

        // Identical arrays
        byte[] a = {10, 20, 30};
        byte[] b = {10, 20, 30};

        System.out.println("Identical Arrays: "
                           + firstDiffIndex(a, b));

        // One array is a prefix of another
        byte[] x = {10, 20, 30, 40};
        byte[] y = {10, 20};

        System.out.println("Prefix Difference: "
                           + firstDiffIndex(x, y));
    }
}

