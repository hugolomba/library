import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.File;
import java.io.IOException;



public class Library {
    private ArrayList<Book> libraryStorage;


    public Library() {
        this.libraryStorage = new ArrayList<>();
    }

    public int getSize() {
        return this.libraryStorage.size();
    }

    public void add(Book book) {
        libraryStorage.add(book);
    }

    public void borrowBook(String title) {

        Book foundBook = findBook(title);

        if (foundBook == null) {
            System.out.println("Sorry, we don't have this book");
        } else {
            if (foundBook.isAvailable()) {
                foundBook.borrow();
                System.out.println("The book " + foundBook.getTitle() + " has successfully borrowed to you!");

            } else {
                System.out.println("This book is not available!");
            }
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

    public void printBooks() {
        for (Book book: this.libraryStorage) {
            System.out.println(book);
        }
    }

    public void printAvailableBooks() {
        for (Book book: this.libraryStorage) {
            if (book.isAvailable()) {
                System.out.println(book);
            }
        }
    }

    public Book findBook(String title) {
        for (Book book: this.libraryStorage) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                return book;
            }
        }
        return null;
    }




}
