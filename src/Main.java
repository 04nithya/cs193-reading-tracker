import java.io.IOException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws IOException {
        FileStorage storage = new FileStorage("data/books.txt");
        ReadingQueue queue = new ReadingQueue();
        for (Book b : storage.load()) {
            queue.add(b);
        }
        IO.println("Loaded " + queue.size() + " books");

        // Extra test books (priority 1 = highest, 5 = lowest)
        queue.add(new Book("Emma", "Jane Austen", 474, "Classic", 2));
        queue.add(new Book("Neuromancer", "William Gibson", 271, "Sci-Fi", 1));

        // An old entry to test the age points (waiting 200 days)
        queue.add(new Book("Old Book", "Someone", 300, "Test", 4,
            LocalDate.now().minusDays(200), Status.TO_READ));

        // Make one book "reading" so the status filter and recommender skip it
        Book hobbit = queue.findByTitle("The Hobbit");
        if (hobbit != null) {
            hobbit.setStatus(Status.READING);
        }

        IO.println("\nBy priority (1 first):");
        for (Book b : queue.sortedByPriority()) {
            IO.println(b);
        }

        IO.println("\nSci-Fi only:");
        for (Book b : queue.filterByGenre("sci-fi")) {
            IO.println(b);
        }

        IO.println("\nCurrently reading:");
        for (Book b : queue.filterByStatus(Status.READING)) {
            IO.println(b);
        }

        // Recommender
        Recommender recommender = new Recommender();

        IO.println("\nScores (TO_READ books only):");
        for (Book b : queue.filterByStatus(Status.TO_READ)) {
            IO.println(b.getTitle() + ": " + recommender.score(b));
        }

        Book pick = recommender.recommend(queue.getAll());
        if (pick == null) {
            IO.println("\nNothing to recommend!");
        } else {
            IO.println("\nRecommended: " + pick.getTitle());
        }
    }
}
