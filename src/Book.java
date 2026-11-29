import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private int pages;
    private String genre;
    private int priority;
    private LocalDate dateAdded;
    private Status status;
    private  int rating;

    public Book(String title, String author, int pages, String genre, int priority) {
        if ((priority >= 1) && (priority <= 5)) {
            this.priority = priority;
        } else {
            throw new IllegalArgumentException("Priority must be 1-5");
        }

        if ((title == null) || (title.isBlank())) {
            throw new IllegalArgumentException("Enter title");
        } else if (title.contains("|")) {
            throw new IllegalArgumentException("Enter valid title");
        } else {
            this.title = title.trim();
        }

        if ((author == null) || (author.isBlank())) {
            throw new IllegalArgumentException("Enter author");
        } else if (author.contains("|")) {
            throw new IllegalArgumentException("Enter valid author");
        } else {
            this.author = author.trim();
        }

        if ((genre == null) || (genre.isBlank())) {
            throw new IllegalArgumentException("Enter genre");
        } else if (genre.contains("|")) {
            throw new IllegalArgumentException("Enter valid genre");
        } else {
            this.genre = genre.trim();
        }

        if (pages > 0) {
            this.pages = pages;
        } else {
            throw new IllegalArgumentException("Enter pages");
        }
        
        dateAdded = LocalDate.now();
        status = Status.TO_READ;
        rating = 0;
    }

	public Book(String title, String author, int pages, String genre, int priority, LocalDate dateAdded, Status status) {
		this(title, author, pages, genre, priority);
		this.dateAdded = dateAdded;
		this.status = status;
	}

        public Book(String title, String author, int pages, String genre, int priority, LocalDate dateAdded, Status status, int rating) {
                this(title, author, pages, genre, priority, dateAdded, status);
		if (rating != 0) {
			setRating(rating);
		}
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

    public int getRating() {
	return rating;
    }

    public void setStatus(Status status) { 
        this.status = status; 
    }

    public void setRating(int rating) {
	if ((rating < 1) || (rating > 5)) {
		throw new IllegalArgumentException("Rating must be 1-5");
	}
	this.rating = rating;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + pages + " pages, " + genre + ") "
            + "[Priority " + priority + ", " + status + (rating > 0 ? ", rated " + rating : "") + "]";
    }
}
