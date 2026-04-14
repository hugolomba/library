import java.util.ArrayList;

public class Library {
    private final String name;
    private ArrayList<Book> libraryStorage;


    public Library(String name) {
        this.name = name;
        this.libraryStorage = new ArrayList<>();
    }

    public String getName() {
        return this.name;
    }

    public int getSize() {
        return this.libraryStorage.size();
    }

    public void add(Book book) {
        libraryStorage.add(book);
    }

    public void borrowBook(Book book) {

        if (book.isAvailable()) {
            book.borrow();
        }
    }

    public void returnBook(Book book) {

        if (!book.isAvailable()) {
            book.returnBook();
        }
    }

    public int getAvailableBooks() {
        int count = 0;

        for (Book book: this.libraryStorage) {
            if (book.isAvailable()) {
                count++;
            }
        }
        return count;
    }




}
