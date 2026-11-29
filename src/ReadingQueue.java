import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class ReadingQueue {
    private List<Book> books;

    public ReadingQueue() {
        books = new ArrayList<>();
    }

    public boolean add(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        if (findByTitle(book.getTitle()) != null) {
            return false;
        }
        books.add(book);
        return true;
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

    public List<Book> sortedByPriority() {
        List<Book> sorted = new ArrayList<>(books);
        sorted.sort(Comparator.comparingInt(Book::getPriority));
        return sorted;
    }

    public List<Book> sortedByDateAdded() {
        List<Book> sorted = new ArrayList<>(books);
        sorted.sort(Comparator.comparing(Book::getDateAdded));
        return sorted;
    }

    public List<Book> sortedByPages() {
        List<Book> sorted = new ArrayList<>(books);
        sorted.sort(Comparator.comparingInt(Book::getPages));
        return sorted;
    }

    public List<Book> filterByGenre(String genre) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getGenre().equalsIgnoreCase(genre)) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> filterByStatus(Status status) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getStatus() == status) {
                result.add(book);
            }
        }
        return result;
    }

    public boolean markFinished(String title, int rating) {
	Book book = findByTitle(title);
	if (book == null) {
        	return false;
	}	
    	book.setRating(rating);
    	book.setStatus(Status.FINISHED);
    	return true;
    }
}
