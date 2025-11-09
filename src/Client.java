import java.util.List;

// Client class that demonstrates Visitor pattern usage
// Creates documents and applies different visitors to them
// Shows how easy it is to add new operations without changing document classes

public class Client {
    public static void main(String[] args) {
        // Create collection of different document types
        List<Document> documents = List.of(
                new TextDocument("Hello Visitor Pattern"),
                new SpreadsheetDocument(5, 3),
                new PDFDocument("Java Design Patterns")
        );

        // Apply export visitor to all documents
        System.out.println("    Export Operations    ");
        DocumentVisitor exporter = new ExportVisitor();
        documents.forEach(doc -> doc.accept(exporter));

        // Apply word count visitor to all documents  
        System.out.println("\n    Word Count Operations    ");
        DocumentVisitor wordCounter = new WordCountVisitor();
        documents.forEach(doc -> doc.accept(wordCounter));

        // Show accumulated results from word counting
        System.out.println("Total words: " + ((WordCountVisitor)wordCounter).getTotalWords());
    }
}