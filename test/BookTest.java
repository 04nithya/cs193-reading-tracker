import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    @Test
    void validBookStoresFieldsAndDefaults() {
        Book b = new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1);
        assertEquals("Dune", b.getTitle());
        assertEquals("Frank Herbert", b.getAuthor());
        assertEquals(612, b.getPages());
        assertEquals("Sci-Fi", b.getGenre());
        assertEquals(1, b.getPriority());
        assertEquals(Status.TO_READ, b.getStatus());
    }

    @Test
    void priorityZeroThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Book("A", "Author", 300, "Test", 0));
    }

    @Test
    void prioritySixThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Book("A", "Author", 300, "Test", 6));
    }

    @Test
    void zeroPagesThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Book("A", "Author", 0, "Test", 3));
    }

    @Test
    void titleWithPipeThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Book("Bad|Title", "Author", 300, "Test", 3));
    }

    @Test
    void blankAuthorThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Book("A", "   ", 300, "Test", 3));
    }

    @Test
    void nullGenreThrows() {
        assertThrows(IllegalArgumentException.class,
            () -> new Book("A", "Author", 300, null, 3));
    }

    @Test
    void titleIsTrimmed() {
        Book b = new Book("  Dune  ", "Author", 300, "Test", 3);
        assertEquals("Dune", b.getTitle());
    }

    @Test
    void setRatingAcceptsOneToFive() {
    	Book b = new Book("A", "Author", 300, "Test", 3);
    	b.setRating(4);
    	assertEquals(4, b.getRating());
    }

    @Test
    void invalidRatingThrows() {
    	Book b = new Book("A", "Author", 300, "Test", 3);
    	assertThrows(IllegalArgumentException.class, () -> b.setRating(0));
    	assertThrows(IllegalArgumentException.class, () -> b.setRating(6));
    }
}
