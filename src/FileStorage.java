import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.time.format.DateTimeParseException;

public class FileStorage {
    private Path path;

    public FileStorage(String filename) {
        path = Paths.get(filename);
    }

    public void save(List<Book> books) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Book book : books) {
            String line = String.join("|",
                book.getTitle(),
                book.getAuthor(),
                String.valueOf(book.getPages()),
                book.getGenre(),
                String.valueOf(book.getPriority()),
                book.getDateAdded().toString(),
                book.getStatus().name(),
		String.valueOf(book.getRating()));
            lines.add(line);
        }
        Files.createDirectories(path.getParent());
        Files.write(path, lines);
    }

    public List<Book> load() throws IOException {
        List<Book> books = new ArrayList<>();
        if (!Files.exists(path)) {
            return books;
        }

        List<String> lines = Files.readAllLines(path);
        for (String line : lines) {
            String[] parts = line.split("\\|");
            if ((parts.length != 7) && (parts.length != 8)) {
                continue;
            }
            try {
		int rating = (parts.length == 8) ? Integer.parseInt(parts[7]) : 0;
                Book b = new Book(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3], 
                    Integer.parseInt(parts[4]), LocalDate.parse(parts[5]), Status.valueOf(parts[6]), rating);
                books.add(b);
            } catch (IllegalArgumentException | DateTimeParseException e) {
                IO.println("Skipping bad line: " + line);
            }
        }
        return books;
    }
}
