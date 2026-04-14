import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {
    private Library library;

    @BeforeEach
    void setup(){
        library = new Library("Test Name");
    }

    @Test
    public void shouldHaveAName(){
        assertEquals("Test Name", library.getName());
    }

    @Test
    public void libraryStorageShouldStartEmpty(){
        assertEquals(0, library.getSize());
    }

    @Test
    public void libraryStorageShouldHaveOneAfterAddOne() {
        library.add(new Book("Test Book", "Test Author"));
        assertEquals(1, library.getSize());
    }

    @Test
    public void bookShouldNotBeAvailableAfterBorrowed() {
        Book book = new Book("Test", "Test");

        library.borrowBook(book);

        assertFalse(book.isAvailable());
    }

    @Test
    public void bookShouldBeAvailableAfterReturned() {
        Book book = new Book("Test", "Test");
        library.borrowBook(book);
        library.returnBook(book);
        assertTrue(book.isAvailable());
    }

    @Test
    public void shouldReturnNumberOfAvailableBooks() {
        Book book1 = new Book("Book 1", "Author");
        Book book2 = new Book("Book 2", "Author");
        Book book3 = new Book("Book 3", "Author");

        library.add(book1);
        library.add(book2);
        library.add(book3);

        library.borrowBook(book1);

        assertEquals(2, library.getAvailableBooks());
    }
}
