
import java.util.Arrays;

public class UnsignedHeaderComparison {

    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] header200 = {(byte) 200};
        byte[] header50 = {(byte) 50};
        byte[] header127 = {(byte) 127};

        assert compareUnsignedHeaders(header200, header50) > 0
            : "200 should be greater than 50";

        assert compareUnsignedHeaders(header200, header127) > 0
            : "200 should be greater than 127";

        System.out.println("200 is greater than 50: true");
        System.out.println("200 is greater than 127: true");
        System.out.println("All assertions passed!");
    }
}
