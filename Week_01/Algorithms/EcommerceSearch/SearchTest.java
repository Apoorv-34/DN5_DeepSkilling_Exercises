import java.util.Arrays;

public class SearchTest {
    public static void main(String[] args) {
        System.out.println("=== Flat E-commerce Product Search Verification ===");

        Product[] products = {
            new Product("P104", "Wireless Mouse", "Electronics"),
            new Product("P101", "Mechanical Keyboard", "Electronics"),
            new Product("P105", "USB-C Hub", "Accessories"),
            new Product("P103", "Noise Cancelling Headphones", "Audio"),
            new Product("P102", "Gaming Monitor", "Electronics")
        };

        String targetId = "P103";
        System.out.println("\nLinear Search for " + targetId + "...");
        long startLinear = System.nanoTime();
        Product foundLinear = SearchAlgorithms.linearSearch(products, targetId);
        long endLinear = System.nanoTime();
        System.out.println("Result: " + (foundLinear != null ? foundLinear : "Not Found"));
        System.out.println("Linear Search Time: " + (endLinear - startLinear) + " ns");

        System.out.println("\nSorting and Binary Search for " + targetId + "...");
        Arrays.sort(products);
        long startBinary = System.nanoTime();
        Product foundBinary = SearchAlgorithms.binarySearch(products, targetId);
        long endBinary = System.nanoTime();
        System.out.println("Result: " + (foundBinary != null ? foundBinary : "Not Found"));
        System.out.println("Binary Search Time: " + (endBinary - startBinary) + " ns");

        System.out.println("\n=== End of Verification ===");
    }
}
