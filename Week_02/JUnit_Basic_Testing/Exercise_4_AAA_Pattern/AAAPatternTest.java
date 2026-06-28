import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AAAPatternTest {
    private List<String> listFixture;

    @BeforeEach
    public void setUp() {
        System.out.println("Running @BeforeEach Setup...");
        listFixture = new ArrayList<>();
        listFixture.add("Apple");
        listFixture.add("Banana");
    }

    @AfterEach
    public void tearDown() {
        System.out.println("Running @AfterEach Teardown...");
        listFixture.clear();
        listFixture = null;
    }

    @Test
    public void testAddElementUsingAAA() {
        System.out.println("Executing testAddElementUsingAAA...");
        String newItem = "Cherry";
        listFixture.add(newItem);
        assertEquals(3, listFixture.size());
        assertTrue(listFixture.contains("Cherry"));
    }
}
