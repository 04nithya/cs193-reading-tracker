import java.util.ArrayList;
import java.util.List;

public class ReadingQueue {
    private List<Book> books;

    public ReadingQueue() {
        books = new ArrayList<>();
    }

    public void add(Book book) {
        books.add(book);
    }

    public boolean remove(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                books.remove(book);
                return true;
            }
        }
        return false;
    }

    public Book findByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public List<Book> getAll() {
        return new ArrayList<>(books);
    }

    public int size() {
        return books.size();
    }
}
