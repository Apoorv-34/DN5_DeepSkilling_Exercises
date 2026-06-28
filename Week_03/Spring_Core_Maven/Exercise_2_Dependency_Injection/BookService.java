public class BookService {
    private BookRepository bookRepository;

    public void setBookRepository(BookRepository bookRepository) {
        System.out.println("[BookService] Setter injection called: injecting BookRepository dependency.");
        this.bookRepository = bookRepository;
    }

    public void executeService() {
        System.out.println("[BookService] Delegating book retrieval to BookRepository...");
        if (bookRepository != null) {
            bookRepository.getBooks();
            System.out.println("[BookService] Service execution finished successfully!");
        } else {
            System.err.println("[BookService] Error: BookRepository is not injected!");
        }
    }
}
