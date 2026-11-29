import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private int pages;
    private String genre;
    private int priority;
    private LocalDate dateAdded;
    private Status status;

    public Book(String title, String author, int pages, String genre, int priority) {
        if ((priority >= 1) && (priority <= 5)) {
            this.priority = priority;
        } else {
            throw new IllegalArgumentException("Priority must be 1-5");
        }
        if (pages > 0) {
            this.pages = pages;
        } else {
            throw new IllegalArgumentException("Book must have pages");
        }
        if ((title == null) || (title.equals(""))) {
            throw new IllegalArgumentException("Enter title");
        } else {
            this.title = title;
        }
        if ((author == null) || (author.equals(""))) {
            throw new IllegalArgumentException("Enter author");
        } else {
            this.author = author;
        }
        if ((genre == null) || (genre.equals(""))) {
            throw new IllegalArgumentException("Enter genre");
        } else {
            this.genre = genre;
        }
        dateAdded = LocalDate.now();
        status = Status.TO_READ;
    }

	public Book(String title, String author, int pages, String genre, int priority, LocalDate dateAdded, Status status) {
		this(title, author, pages, genre, priority);
		this.dateAdded = dateAdded;
		this.status = status;
	}		

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public String getGenre() {
        return genre;
    }

    public int getPriority() {
        return priority;
    }

    public LocalDate getDateAdded() {
        return dateAdded;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) { 
        this.status = status; 
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + pages + " pages, " + genre + ") "
            + "[Priority " + priority + "]";
    }
}
