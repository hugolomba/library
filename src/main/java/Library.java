import java.io.FileWriter;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.File;
import java.io.IOException;
import java.util.List;


public class Library {
    private ArrayList<Book> libraryStorage;


    public Library() {
        this.libraryStorage = new ArrayList<>();
        loadFromFile();
    }

    public void loadFromFile() {
        try {
            List<String> lines = Files.readAllLines(Paths.get("library.csv"));

            for (String line : lines) {
                String[] parts = line.split(",");
                String title = parts[0];
                String author = parts[1];
                boolean available = Boolean.parseBoolean(parts[2]);

                libraryStorage.add(new Book(title, author, available));
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public void saveToFile() {
        System.out.println("Start saving your books...");
        try (FileWriter fileWriter = new FileWriter("library.csv", false)) {
            for (Book book : libraryStorage) {
                String line = book.getTitle() + "," + book.getAuthor() + "," + book.isAvailable() + "\n";
                fileWriter.write(line);
            }

            System.out.println("All the books have been saved!");

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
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
