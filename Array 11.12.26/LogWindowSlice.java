
import java.util.Arrays;

public class LogWindowSlice {

    static double[] extractWindow(double[] samples,
                                  int start, int end) {

        if (start < 0 || start > end) {
            throw new IllegalArgumentException(
                "Invalid start or end index"
            );
        }

        // Extract array from start to end
        // Missing elements are automatically filled with 0.0
        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {

        double[] samples = {10.5, 20.5, 30.5, 40.5};

        System.out.println("Original Array: "
                           + Arrays.toString(samples));

        double[] result = extractWindow(samples, 1, 6);

        System.out.println("Extracted Window: "
                           + Arrays.toString(result));
    }
}
