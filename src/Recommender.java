import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class Recommender {

    public double score(Book book) {
        double priorityPoints = (6 - book.getPriority()) * 10;
        long daysWaiting = ChronoUnit.DAYS.between(book.getDateAdded(), LocalDate.now());
        double agePoints = daysWaiting * 0.5;
        return priorityPoints + agePoints;
    }
    
    public Book recommend(List<Book> books) {
   	Book best = null;
    	double bestScore = -1;
    	for (Book book : books) {
        	if (book.getStatus() != Status.TO_READ) {
            		continue;
        	}	
        	double s = score(book);
        	if (best == null || s > bestScore) {
            		best = book;
            		bestScore = s;
        	}
    	}
    	return best;
    }	
}
