
class TelescopingReport {
    String title, author, format, colour;
    int pages;

    TelescopingReport(String title) {
        this(title, "Unknown");
    }

    TelescopingReport(String title, String author) {
        this(title, author, 1);
    }

    TelescopingReport(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }

    TelescopingReport(String title, String author, int pages, String format) {
        this(title, author, pages, format, "Black and White");
    }

    TelescopingReport(String title, String author, int pages,
                      String format, String colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    void display() {
        System.out.println(title + " | " + author + " | " +
                pages + " pages | " + format + " | " + colour);
    }
}

class FactoryReport {
    String title, author, format, colour;
    int pages;

    private FactoryReport(String title, String author, int pages,
                          String format, String colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    static FactoryReport quick(String title) {
        return new FactoryReport(title, "Unknown", 1,
                "PDF", "Black and White");
    }

    static FactoryReport full(String title, String author, int pages) {
        return new FactoryReport(title, author, pages,
                "PDF", "Black and White");
    }

    void display() {
        System.out.println(title + " | " + author + " | " +
                pages + " pages | " + format + " | " + colour);
    }
}

class BuilderReport {
    String title, author, format, colour;
    int pages;

    private BuilderReport(Builder b) {
        title = b.title;
        author = b.author;
        pages = b.pages;
        format = b.format;
        colour = b.colour;
    }

    static class Builder {
        String title, author = "Unknown";
        String format = "PDF";
        String colour = "Black and White";
        int pages = 1;

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(String colour) {
            this.colour = colour;
            return this;
        }

        BuilderReport build() {
            return new BuilderReport(this);
        }
    }

    void display() {
        System.out.println(title + " | " + author + " | " +
                pages + " pages | " + format + " | " + colour);
    }
}

public class ReportBuilderDemo {
    public static void main(String[] args) {

        System.out.println("A. Telescoping Constructor");
        TelescopingReport r1 = new TelescopingReport(
                "AI Report", "Anishka", 10, "PDF", "Colour");
        r1.display();

        System.out.println("\nB. Static Factory Method");
        FactoryReport r2 = FactoryReport.full(
                "AI Report", "Anishka", 10);
        r2.format = "PDF";
        r2.colour = "Colour";
        r2.display();

        System.out.println("\nC. Builder Pattern");
        BuilderReport r3 = new BuilderReport.Builder("AI Report")
                .author("Anishka")
                .pages(10)
                .format("PDF")
                .colour("Colour")
                .build();
        r3.display();
    }
}


