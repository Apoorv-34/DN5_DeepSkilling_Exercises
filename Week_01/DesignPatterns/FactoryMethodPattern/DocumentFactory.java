public abstract class DocumentFactory {
    public abstract Document createDocument();

    public void processDocument() {
        Document doc = createDocument();
        System.out.println("Processing: " + doc.getClass().getSimpleName());
        doc.open();
        doc.save();
        doc.close();
        System.out.println("--- Done ---\n");
    }
}
