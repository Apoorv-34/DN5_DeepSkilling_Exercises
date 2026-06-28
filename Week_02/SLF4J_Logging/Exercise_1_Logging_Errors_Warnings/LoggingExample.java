import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingExample {
    private static final Logger logger = LoggerFactory.getLogger(LoggingExample.class);

    public static void main(String[] args) {
        System.out.println("=== SLF4J Logging Demonstration (Flat Folder) ===");
        logger.error("This is an error message");
        logger.warn("This is a warning message");
        System.out.println("=== End of Logging Example ===");
    }
}
