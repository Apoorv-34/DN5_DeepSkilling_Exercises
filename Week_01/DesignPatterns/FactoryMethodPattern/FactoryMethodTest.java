public class FactoryMethodTest {
    public static void main(String[] args) {
        System.out.println("=== Flat Factory Method Pattern Verification ===");

        System.out.println("--- Testing Word Factory ---");
        DocumentFactory wordFactory = new WordDocumentFactory();
        wordFactory.processDocument();

        System.out.println("--- Testing PDF Factory ---");
        DocumentFactory pdfFactory = new PdfDocumentFactory();
        pdfFactory.processDocument();

        System.out.println("--- Testing Excel Factory ---");
        DocumentFactory excelFactory = new ExcelDocumentFactory();
        excelFactory.processDocument();

        System.out.println("=== End of Verification ===");
    }
}
