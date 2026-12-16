
import java.util.Arrays;

public class NestedGridIntegrity {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Anu", 100, 95.5},
            {"Bala", 200, new Object[]{"Pass", 85}}
        };

        Object[][] sheet2 = {
            {"Anu", 100, 95.5},
            {"Bala", 200, new Object[]{"Pass", 85}}
        };

        System.out.println("Sheets Equal: " +
            areSheetsEqual(sheet1, sheet2));

        System.out.println("Sheet 1 Digest: " +
            sheetDigest(sheet1));

        System.out.println("Sheet 2 Digest: " +
            sheetDigest(sheet2));

        System.out.println("Digests Equal: " +
            (sheetDigest(sheet1) == sheetDigest(sheet2)));
    }
}
