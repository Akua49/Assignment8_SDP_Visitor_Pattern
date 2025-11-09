// PDF document - third concrete element in our structure.
// Shows how we can extend document types without modifying existing visitors

public class PDFDocument implements Document {
    private String title;

    public PDFDocument(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    // Standard accept implementation for PDF type
    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }
}