import java.util.ArrayList;

class LibraryBook {
    private String isbn, title, author;
    private double price;

    LibraryBook(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    String getIsbn() {
        return isbn;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}

class Library {
    private ArrayList<LibraryBook> books = new ArrayList<>();

    void add(LibraryBook book) {
        if (search(book.getIsbn()) != null)
            System.out.println("Duplicate ISBN: " + book.getIsbn());
        else
            books.add(book);
    }

    LibraryBook search(String isbn) {
        for (LibraryBook b : books)
            if (b.getIsbn().equalsIgnoreCase(isbn))
                return b;
        return null;
    }

    void remove(String isbn) {
        LibraryBook b = search(isbn);
        if (b == null)
            System.out.println("Book not found.");
        else
            books.remove(b);
    }

    void displayAll() {
        for (LibraryBook b : books)
            b.display();
    }
}

void main() {
    Library lib = new Library();
    lib.add(new LibraryBook("B101", "Java Basics", "ABC", 450));
    lib.add(new LibraryBook("B102", "Learn Java", "XYZ", 550));
    lib.add(new LibraryBook("B102", "Duplicate", "Someone", 300));

    System.out.println("Search B102:");
    LibraryBook found = lib.search("B102");
    if (found != null)
        found.display();

    lib.remove("B101");
    System.out.println("Remaining books:");
    lib.displayAll();
}
