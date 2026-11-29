import java.io.IOException;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        FileStorage storage = new FileStorage("data/books.txt");
        ReadingQueue queue = new ReadingQueue();
        Recommender recommender = new Recommender();

        for (Book b : storage.load()) {
            queue.add(b);
        }

        boolean running = true;
        while (running) {
            IO.println("\n1) Add  2) List  3) Remove  4) Recommend  5) Sort  6) Filter  7) Finish 8) Quit");
            String choice = IO.readln("> ");
            switch (choice) {
                case "1" -> {
                    String input = IO.readln("Enter book details: Title,Author,Pages,Genre,Priority\n> ");
                    String[] parts = input.split(",");
                    if (parts.length != 5) {
                        IO.println("Please enter exactly 5 fields separated by commas.");
                    } else {
                        try {
                            Book book = new Book(
                                parts[0].trim(),
                                parts[1].trim(),
                                Integer.parseInt(parts[2].trim()),
                                parts[3].trim(),
                                Integer.parseInt(parts[4].trim()));
                            if (queue.add(book)) {
                                IO.println("Added " + book.getTitle());
                            } else {
                                IO.println(book.getTitle() + " is already in your queue.");
                            }
                        } catch (IllegalArgumentException e) {
                            IO.println("Could not add book: " + e.getMessage());
                        }
                    }
                }
                case "2" -> {
                    if (queue.size() == 0) {
                        IO.println("Your queue is empty.");
                    } else {
                        for (Book b : queue.getAll()) {
                            IO.println(b);
                        }
                    }
                }
                case "3" -> {
                    String name = IO.readln("Enter title to remove:\n>");
                    if (queue.remove(name.trim())) {
                        IO.println("Removed " + name.trim());
                    } else {
                        IO.println("No book titled \"" + name.trim() + "\" found.");
                    }
                }
                case "4" -> {
                    Book pick = recommender.recommend(queue.getAll());
                    if (pick == null) {
                        IO.println("Nothing to recommend. Add some books to read first!");
                    } else {
                        IO.println("Recommended: " + pick);
                    }
                }
                case "5" -> {
                    String how = IO.readln("Sort by (priority/date/pages): ").trim().toLowerCase();
                    List<Book> sorted = switch (how) {
                        case "priority" -> queue.sortedByPriority();
                        case "date" -> queue.sortedByDateAdded();
                        case "pages" -> queue.sortedByPages();
                        default -> null;
                    };
                    if (sorted == null) {
                        IO.println("Choose priority, date, or pages.");
                    } else if (sorted.isEmpty()) {
                        IO.println("Your queue is empty.");
                    } else {
                        for (Book b : sorted) {
                            IO.println(b);
                        }
                    }
                }
                case "6" -> {
                    String by = IO.readln("Filter by (genre/status): ").trim().toLowerCase();
                    List<Book> results = null;
                    if (by.equals("genre")) {
                        String genre = IO.readln("Genre: ").trim();
                        results = queue.filterByGenre(genre);
                    } else if (by.equals("status")) {
                        String s = IO.readln("Status (to_read/reading/finished): ").trim().toUpperCase();
                        try {
                            results = queue.filterByStatus(Status.valueOf(s));
                        } catch (IllegalArgumentException e) {
                            IO.println("Choose to_read, reading, or finished.");
                        }
                    } else {
                        IO.println("Choose genre or status.");
                    }
                    if (results != null) {
                        if (results.isEmpty()) {
                            IO.println("No matching books.");
                        } else {
                            for (Book b : results) {
                                IO.println(b);
                            }
                        }
                    }
                }
		case "7" -> {
		    String title = IO.readln("Title of finished book: ").trim();
                    try {
                        int rating = Integer.parseInt(IO.readln("Rating (1-5): ").trim());
                        if (queue.markFinished(title, rating)) {
                            IO.println("Marked " + title + " as finished.");
                        } else {
                            IO.println("No book titled \"" + title + "\" found.");
                        }
                    } catch (IllegalArgumentException e) {
                        IO.println("Could not finish book: " + e.getMessage());
                    }
                }
                case "8" -> running = false;
                default -> IO.println("Pick a number from the menu.");
            }
        }
        storage.save(queue.getAll());
        IO.println("Saved. Goodbye!");
    }
}
