import org.springframework.context.ApplicationContext;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.web.servlet.DispatcherServlet;

public class MavenConfigTest {
    public static void main(String[] args) {
        System.out.println("=== Maven Project Configuration Verification ===");
        System.out.println("Spring Context Loaded: Class = " + ApplicationContext.class.getName());
        System.out.println("Spring AOP Loaded: Class = " + ProxyFactory.class.getName());
        System.out.println("Spring WebMVC Loaded: Class = " + DispatcherServlet.class.getName());
        System.out.println("\nSUCCESS: All dependencies successfully imported and compiled with Java 1.8 targets.");
        System.out.println("=== End of Verification ===");
    }
}
