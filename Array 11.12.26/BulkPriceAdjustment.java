
import java.util.Arrays;

public class BulkPriceAdjustment {

    public static double[] computeDailyBalances(double initialCapital, double[] factors) {

        if (!Double.isFinite(initialCapital) ||
            !Arrays.stream(factors).allMatch(Double::isFinite)) {
            throw new IllegalArgumentException("Values must be finite");
        }

        double[] balances = factors.clone();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        if (!Arrays.stream(balances).allMatch(Double::isFinite)) {
            throw new ArithmeticException("Balance is not finite");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000.0;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        System.out.println("Daily Balances: " + Arrays.toString(result));
    }
}
