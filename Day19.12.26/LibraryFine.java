
class Book {
    String title;
    String author;
    String isbn;

    Book(String title) {
        this(title, "Unknown");
    }

    Book(String title, String author) {
        this(title, author, "Not Assigned");
    }

    Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    void display() {
        System.out.println(title + " by " + author);
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    // Borrow one book with default duration.
    void borrow(Book book) {
        System.out.println(name + " borrowed: " + book.title +
                " for 14 days");
    }

    // Borrow one book with a specified duration.
    void borrow(Book book, int days) {
        System.out.println(name + " borrowed: " + book.title +
                " for " + days + " days");
    }

    // Borrow multiple books using varargs.
    void borrow(Book... books) {
        System.out.println(name + " borrowed multiple books:");

        for (Book book : books) {
            System.out.println("- " + book.title);
        }
    }

    // Fine calculation for days.
    int calculateFine(int days) {
        int lateDays = Math.max(0, days - 14);
        return lateDays * 5;
    }

    // Fine calculation for milliseconds.
    // Convert milliseconds into complete or partial days.
    long calculateFine(long milliseconds) {
        long dayMilliseconds = 24L * 60L * 60L * 1000L;

        long days = (milliseconds + dayMilliseconds - 1)
                / dayMilliseconds;

        long lateDays = Math.max(0L, days - 14L);
        return lateDays * 5L;
    }

    // Premium members pay half the normal fine.
    int calculateFine(int days, boolean isPremiumMember) {
        int fine = calculateFine(days);

        if (isPremiumMember) {
            fine = fine / 2;
        }

        return fine;
    }
}

public class LibraryFine {
    public static void main(String[] args) {

        Book b1 = new Book("Java Basics");
        Book b2 = new Book("Python Programming", "John");
        Book b3 = new Book("Machine Learning", "David", "ISBN123");

        Member m = new Member("Anishka");

        System.out.println("Borrowing books:");

        // Selects borrow(Book).
        m.borrow(b1);

        // Selects borrow(Book, int).
        m.borrow(b2, 20);

        // Selects borrow(Book...) because multiple books are supplied.
        m.borrow(b1, b2, b3);

        System.out.println("\nFine details:");

        // int argument selects calculateFine(int).
        System.out.println("Normal fine: Rs." +
                m.calculateFine(20));

        // long argument selects calculateFine(long).
        // This value represents 20 days in milliseconds.
        long twentyDays = 20L * 24L * 60L * 60L * 1000L;

        System.out.println("Fine using milliseconds: Rs." +
                m.calculateFine(twentyDays));

        // Selects calculateFine(int, boolean).
        System.out.println("Premium fine: Rs." +
                m.calculateFine(20, true));

        // Widening: int can widen to long.
        // Therefore calculateFine(long) is selected here.
        System.out.println("Fine using widened long: Rs." +
                m.calculateFine(20L));
    }
}
