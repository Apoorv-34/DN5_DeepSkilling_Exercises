import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LibraryManagementApplication {
    public static void main(String[] args) {
        System.out.println("=== Library Management Application (Basic Configuration) ===");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        BookRepository repo = (BookRepository) context.getBean("bookRepository");
        repo.getBooks();
        BookService service = (BookService) context.getBean("bookService");
        service.executeService();
        System.out.println("=== End of Verification ===");
    }
}
