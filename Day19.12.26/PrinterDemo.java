
class Printer {

    void print(int value) {
        System.out.println("int: " + value);
    }

    void print(long value) {
        System.out.println("long: " + value);
    }

    void print(double value) {
        System.out.println("double: " + value);
    }

    void print(char value) {
        System.out.println("char: " + value);
    }

    void print(String value) {
        System.out.println("String: " + value);
    }

    void print(int[] values) {
        System.out.print("int array: ");
        for (int n : values) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    void print(Object value) {
        System.out.println("Object: " + value);
    }

    void print(String... values) {
        System.out.print("String varargs: ");
        for (String s : values) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}

public class PrinterDemo {
    public static void main(String[] args) {
        Printer p = new Printer();

        p.print(100);
        p.print(100L);
        p.print(10.5);
        p.print('A');
        p.print("Hello");
        p.print(new int[]{10, 20, 30});

        // Widening: short -> int
        p.print((short) 5);

        // Widening: byte -> int
        p.print((byte) 2);

        // Widening: float -> double
        p.print(5.5f);

        // Integer chooses Object (reference widening)
        // instead of unboxing to int.
        Integer number = 50;
        p.print(number);

        // Character chooses Object (reference widening)
        // instead of unboxing to char.
        Character letter = 'B';
        p.print(letter);

        // Cast null to String to select print(String).
        p.print((String) null);

        // Cast null to Object to select print(Object).
        p.print((Object) null);

        // Two String arguments select varargs.
        p.print("a", "b");

        // A String[] argument selects the String... overload.
        p.print(new String[]{"a", "b"});
    }
}

