import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class RecommenderTest {

    @Test
    void priorityOneScoresHigherThanPriorityFive() {
        Recommender r = new Recommender();
        Book high = new Book("A", "Author", 300, "Test", 1);
        Book low = new Book("B", "Author", 300, "Test", 5);
        assertTrue(r.score(high) > r.score(low));
    }

    @Test
    void oldBookScoresHigherThanNewBook() {
        Recommender r = new Recommender();
        Book newBook = new Book("A", "Author", 300, "Test", 1);
        Book oldBook = new Book("B", "Author", 300, "Test", 1, LocalDate.now().minusDays(100), Status.TO_READ);
        assertTrue(r.score(oldBook) > r.score(newBook));
    }

    @Test
    void recommendGivesHighestPriorityRecommendation() {
        Recommender r = new Recommender();
        Book b1 = new Book("A", "Author", 300, "Test", 5);
        Book b2 = new Book("B", "Author", 300, "Test", 1);
        Book b3 = new Book("C", "Author", 300, "Test", 3);
        assertEquals(b2, r.recommend(List.of(b1, b2, b3)));
    }

    @Test
    void recommendSkipsBooksThatAreReading() {
        Recommender r = new Recommender();
        Book reading = new Book("A", "Author", 300, "Test", 1);
        reading.setStatus(Status.READING);
        Book waiting = new Book("B", "Author", 300, "Test", 5);
        assertEquals(waiting, r.recommend(List.of(reading, waiting)));
    }

    @Test
    void recommendSkipsFinishedBooks() {
        Recommender r = new Recommender();
        Book finished = new Book("A", "Author", 300, "Test", 1);
        finished.setStatus(Status.FINISHED);
        Book waiting = new Book("B", "Author", 300, "Test", 5);
        assertEquals(waiting, r.recommend(List.of(finished, waiting)));
    }

    @Test
    void recommendReturnsNullForEmptyList() {
        Recommender r = new Recommender();
        assertNull(r.recommend(List.of()));
    }

    @Test
    void recommendReturnsNullWhenNothingIsToRead() {
        Recommender r = new Recommender();
        Book reading = new Book("A", "Author", 300, "Test", 1);
        reading.setStatus(Status.READING);
        Book finished = new Book("B", "Author", 300, "Test", 2);
        finished.setStatus(Status.FINISHED);
        assertNull(r.recommend(List.of(reading, finished)));
    }

    @Test
    void recommendPrefersOldBookOverHigherPriority() {
        Recommender r = new Recommender();
        Book newHigh = new Book("A", "Author", 300, "Test", 1);
        Book oldLow = new Book("B", "Author", 300, "Test", 4,
            LocalDate.now().minusDays(200), Status.TO_READ);
        assertEquals(oldLow, r.recommend(List.of(newHigh, oldLow)));
    }
}
