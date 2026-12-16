
import java.util.ArrayList;

class LibraryItem {
    int id;
    String title;
    int year;

    static int itemCount = 0;

    // Default constructor
    LibraryItem() {
        itemCount++;
    }

    // Parameterized constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        itemCount++;
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this.id = item.id;
        this.title = item.title;
        this.year = item.year;
        itemCount++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }

    String borrowingStatus() {
        return "Borrowable";
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    // Default constructor
    Book() {
        super();
    }

    // Parameterized constructor
    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    // Copy constructor
    Book(Book b) {
        super(b);
        this.author = b.author;
        this.pages = b.pages;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    // Copy constructor
    ReferenceBook(ReferenceBook r) {
        super(r);
        this.edition = r.edition;
        this.isRestricted = r.isRestricted;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    double lateFee(int days) {
        return 0;
    }

    String borrowingStatus() {
        return isRestricted ? "Cannot be borrowed" : "Borrowable";
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    // Default constructor
    Magazine() {
        super();
    }

    // Parameterized constructor
    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    // Copy constructor
    Magazine(Magazine m) {
        super(m);
        this.issueNumber = m.issueNumber;
        this.publisher = m.publisher;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days * 1;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        // Full details
        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James Gosling", 500
        );

        // Placeholder entry
        Magazine m1 = new Magazine();

        // Duplicate of existing book
        Book b2 = new Book(b1);

        // Reference book
        ReferenceBook r1 = new ReferenceBook(
            102, "Computer Science Encyclopedia", 2023,
            "John Smith", 800, 2, true
        );

        items.add(b1);
        items.add(m1);
        items.add(b2);
        items.add(r1);

        System.out.println("LIBRARY DETAILS\n");

        for (LibraryItem item : items) {

            item.display();

            System.out.println("Borrowing Status: "
                               + item.borrowingStatus());

            System.out.println("Late Fee for 5 Days: Rs."
                               + item.lateFee(5));

            System.out.println();
        }

        System.out.println("Total Library Items Created: "
                           + LibraryItem.itemCount);
    }
}
