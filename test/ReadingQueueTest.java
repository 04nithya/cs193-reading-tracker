import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class ReadingQueueTest {

    @Test
    void addIncreasesSize() {
        ReadingQueue q = new ReadingQueue();
        assertTrue(q.add(new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1)));
        assertEquals(1, q.size());
    }

    @Test
    void addDuplicateTitleReturnsFalse() {
        ReadingQueue q = new ReadingQueue();
        q.add(new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1));
        assertFalse(q.add(new Book("Dune", "Someone", 100, "Test", 3)));
        assertEquals(1, q.size());
    }

    @Test
    void addDuplicateIgnoresCase() {
        ReadingQueue q = new ReadingQueue();
        q.add(new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1));
        assertFalse(q.add(new Book("dUNE", "Someone", 100, "Test", 3)));
    }

    @Test
    void addNullThrows() {
        ReadingQueue q = new ReadingQueue();
        assertThrows(IllegalArgumentException.class, () -> q.add(null));
    }

    @Test
    void findByTitleIgnoresCase() {
        ReadingQueue q = new ReadingQueue();
        Book dune = new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1);
        q.add(dune);
        assertEquals(dune, q.findByTitle("dune"));
    }

    @Test
    void findByTitleReturnsNullWhenMissing() {
        ReadingQueue q = new ReadingQueue();
        assertNull(q.findByTitle("Nothing"));
    }

    @Test
    void removeExistingBookReturnsTrue() {
        ReadingQueue q = new ReadingQueue();
        q.add(new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1));
        assertTrue(q.remove("DUNE"));
        assertEquals(0, q.size());
    }

    @Test
    void removeMissingBookReturnsFalse() {
        ReadingQueue q = new ReadingQueue();
        assertFalse(q.remove("Nothing"));
    }

    @Test
    void getAllReturnsCopy() {
        ReadingQueue q = new ReadingQueue();
        q.add(new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1));
        List<Book> copy = q.getAll();
        copy.clear();
        assertEquals(1, q.size());
    }

    @Test
    void sortedByPriorityPutsOneFirst() {
        ReadingQueue q = new ReadingQueue();
        Book low = new Book("A", "Author", 300, "Test", 5);
        Book high = new Book("B", "Author", 300, "Test", 1);
        Book mid = new Book("C", "Author", 300, "Test", 3);
        q.add(low);
        q.add(high);
        q.add(mid);
        assertEquals(List.of(high, mid, low), q.sortedByPriority());
    }

    @Test
    void sortedByPagesPutsShortestFirst() {
        ReadingQueue q = new ReadingQueue();
        Book longBook = new Book("A", "Author", 600, "Test", 3);
        Book shortBook = new Book("B", "Author", 100, "Test", 3);
        q.add(longBook);
        q.add(shortBook);
        assertEquals(shortBook, q.sortedByPages().get(0));
    }

    @Test
    void sortingDoesNotChangeStoredOrder() {
        ReadingQueue q = new ReadingQueue();
        Book first = new Book("A", "Author", 300, "Test", 5);
        Book second = new Book("B", "Author", 300, "Test", 1);
        q.add(first);
        q.add(second);
        q.sortedByPriority();
        assertEquals(first, q.getAll().get(0));
    }

    @Test
    void filterByGenreIgnoresCaseAndExcludesOthers() {
        ReadingQueue q = new ReadingQueue();
        Book scifi = new Book("A", "Author", 300, "Sci-Fi", 1);
        Book classic = new Book("B", "Author", 300, "Classic", 1);
        q.add(scifi);
        q.add(classic);
        assertEquals(List.of(scifi), q.filterByGenre("sci-fi"));
    }

    @Test
    void filterByGenreWithNoMatchIsEmpty() {
        ReadingQueue q = new ReadingQueue();
        q.add(new Book("A", "Author", 300, "Sci-Fi", 1));
        assertTrue(q.filterByGenre("Horror").isEmpty());
    }

    @Test
    void filterByStatusReturnsOnlyMatching() {
        ReadingQueue q = new ReadingQueue();
        Book reading = new Book("A", "Author", 300, "Test", 1);
        reading.setStatus(Status.READING);
        Book waiting = new Book("B", "Author", 300, "Test", 2);
        q.add(reading);
        q.add(waiting);
        assertEquals(List.of(reading), q.filterByStatus(Status.READING));
    }

    @Test
    void markFinishedSetsStatusAndRating() {
    	ReadingQueue q = new ReadingQueue();
    	Book dune = new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1);
    	q.add(dune);
    	assertTrue(q.markFinished("dune", 5));
    	assertEquals(Status.FINISHED, dune.getStatus());
    	assertEquals(5, dune.getRating());
    }

    @Test
    void markFinishedMissingTitleReturnsFalse() {
    	ReadingQueue q = new ReadingQueue();
    	assertFalse(q.markFinished("Nothing", 3));
    }

    @Test
    void markFinishedWithBadRatingLeavesStatusUnchanged() {
    	ReadingQueue q = new ReadingQueue();
    	Book dune = new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 1);
    	q.add(dune);
    	assertThrows(IllegalArgumentException.class, () -> q.markFinished("Dune", 9));
    	assertEquals(Status.TO_READ, dune.getStatus());
    }
}
