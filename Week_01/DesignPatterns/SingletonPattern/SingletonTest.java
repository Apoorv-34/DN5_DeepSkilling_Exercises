import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SingletonTest {
    public static void main(String[] args) {
        System.out.println("=== Flat Singleton Pattern Verification ===");

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.println("\nRetrieving instances...");
        System.out.println("Logger 1 reference hash: " + System.identityHashCode(logger1));
        System.out.println("Logger 2 reference hash: " + System.identityHashCode(logger2));

        if (logger1 == logger2) {
            System.out.println("\nSUCCESS: Both references point to the same Logger instance.");
        } else {
            System.out.println("\nFAILURE: References point to different instances!");
        }

        logger1.log("Test log from reference 1.");
        logger2.log("Test log from reference 2.");

        System.out.println("\nTesting concurrency:");
        int threadCount = 3;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        
        Runnable getLoggerTask = () -> {
            Logger instance = Logger.getInstance();
            System.out.println("Thread [" + Thread.currentThread().getName() + "] got logger: " + System.identityHashCode(instance));
        };

        for (int i = 0; i < threadCount; i++) {
            executor.submit(getLoggerTask);
        }

        executor.shutdown();
        try {
            executor.awaitTermination(2, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            System.err.println("Thread pool interrupted.");
        }

        System.out.println("\n=== End of Verification ===");
    }
}
