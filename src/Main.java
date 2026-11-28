import java.io.IOException;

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

        // Make one book "reading" so the status filter has something to show
        Book hobbit = queue.findByTitle("The Hobbit");
        if (hobbit != null) {
            hobbit.setStatus(Status.READING);
        }

        IO.println("\nBy priority (1 first):");
        for (Book b : queue.sortedByPriority()) {
            IO.println(b);
        }

        IO.println("\nBy date added (oldest first):");
        for (Book b : queue.sortedByDateAdded()) {
            IO.println(b);
        }

        IO.println("\nBy pages (shortest first):");
        for (Book b : queue.sortedByPages()) {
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

        IO.println("\nHorror (should be empty):");
        for (Book b : queue.filterByGenre("Horror")) {
            IO.println(b);
        }
    }
}
