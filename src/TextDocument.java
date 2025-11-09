// Text document class - one of the concrete elements.
// Implements Document interface and provides specific implementation
// for text-based documents with content

public class TextDocument implements Document {
    private String content;

    public TextDocument(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    // Double dispatch - calls visitor's text-specific method
    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }
}