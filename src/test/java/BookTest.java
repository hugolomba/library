import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {
    private Book book;

    @BeforeEach
    void setup(){
        book = new Book("Test Title", "Test Author");
    }

@Test
public void testBookCreation() {

    assertEquals("Test Title", book.getTitle());
    assertEquals("Test Author", book.getAuthor());
}

@Test
    public void shouldBeAvailableWhenCreated() {
    assertTrue(book.isAvailable());
}

@Test
    public void shouldNotBeAvailableWhenBorrow() {
    book.borrow();
    assertFalse(book.isAvailable());
}

}
