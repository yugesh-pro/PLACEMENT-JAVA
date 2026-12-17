class Book {

    String title;
    int finePerDayPaise;

    Book(String title) {
        this(title, 500);
    }

    Book(String title, int finePerDayPaise) {
        this.title = title;
        this.finePerDayPaise = finePerDayPaise;
    }
}

class Member {

    String name;
    boolean premium;

    Member(String name, boolean premium) {
        this.name = name;
        this.premium = premium;
    }

    void borrow(Book book) {
        System.out.println(name + " borrowed " + book.title +
                " (default period)");
    }

    void borrow(Book book, int days) {
        System.out.println(name + " borrowed " + book.title +
                " for " + days + " days");
    }

    void borrow(Book... books) {

        for (Book b : books) {
            System.out.println(name + " borrowed " + b.title +
                    " (varargs)");
        }
    }

    long calculateFine(int overdueDays, Book book) {

        return Math.max(0, overdueDays) *
                (long) book.finePerDayPaise;
    }

    long calculateFine(long overdueMilliseconds, Book book) {

        long dayMillis = 24L * 60 * 60 * 1000;

        long days = (overdueMilliseconds + dayMillis - 1) / dayMillis;

        return Math.max(0, days) * book.finePerDayPaise;
    }

    long calculateFine(int overdueDays,
                       boolean isPremiumMember, Book book) {

        long fine = calculateFine(overdueDays, book);

        return isPremiumMember ? (fine + 1) / 2 : fine;
    }

    String money(long paise) {

        return "Rs. " + (paise / 100) + "." +
                String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        Book b1 = new Book("Java Basics");
        Book b2 = new Book("Data Structures", 700);

        Member m = new Member("Arun", false);

        m.borrow(b1);
        m.borrow(b2, 14);
        m.borrow(b1, b2);

        System.out.println("Fine by days: " +
                m.money(m.calculateFine(3, b1)));

        System.out.println("Fine by milliseconds: " +
                m.money(m.calculateFine(172800000L, b2)));

        System.out.println("Premium fine: " +
                m.money(m.calculateFine(3, true, b1)));
    }
}
