public class Main {
    public static void main(String[] args) {
        ReadingQueue queue = new ReadingQueue();
        queue.add(new Book("Dune", "Frank Herbert", 612, "Sci-Fi", 5));
        queue.add(new Book("The Hobbit", "J.R.R. Tolkien", 310, "Fantasy", 3));

        System.out.println("Size: " + queue.size());
        for (Book b : queue.getAll()) {
            System.out.println(b);
        }

        System.out.println(queue.findByTitle("dune"));
        System.out.println("Removed: " + queue.remove("The Hobbit"));
        System.out.println("Size: " + queue.size());
    }
}   
