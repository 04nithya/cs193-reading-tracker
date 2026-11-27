import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        FileStorage storage = new FileStorage("data/books.txt");
        ReadingQueue queue = new ReadingQueue();
        for (Book b : storage.load()) {
            queue.add(b);
        }
        IO.println("Loaded " + queue.size() + " books");
        for (Book b : queue.getAll()) {
            IO.println(b);
        }
    }
}
