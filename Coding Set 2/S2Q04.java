import java.util.ArrayList;

public class S2Q04 {
    static class Book {
        private String isbn;
        private String title;
        private String author;
        private double price;

        Book(String isbn, String title, String author, double price) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public String getIsbn() {
            return isbn;
        }

        public void display() {
            System.out.println(isbn + " | " + title + " | " + author + " | " + price);
        }
    }

    static class Library {
        private ArrayList<Book> books = new ArrayList<>();

        public boolean addBook(Book book) {
            if (findBook(book.getIsbn()) != null)
                return false;
            books.add(book);
            return true;
        }

        public Book findBook(String isbn) {
            for (Book book : books) {
                if (book.getIsbn().equals(isbn))
                    return book;
            }
            return null;
        }

        public boolean removeBook(String isbn) {
            Book book = findBook(isbn);
            if (book == null)
                return false;
            books.remove(book);
            return true;
        }

        public void displayAll() {
            for (Book book : books)
                book.display();
        }
    }

    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("B101", "Java Basics", "Rao", 350));
        library.addBook(new Book("B102", "Learning Java", "Khan", 420));
        System.out.println("Search B102:");
        Book found = library.findBook("B102");
        if (found != null)
            found.display();
        library.removeBook("B101");
        System.out.println("Remaining books:");
        library.displayAll();
    }
}
