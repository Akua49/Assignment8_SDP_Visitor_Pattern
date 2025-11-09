// Interface for all documents that can be visited by DocumentVisitor.
// This is the Element interface in Visitor pattern.
// Each document must implement accept() method to allow visitors

public interface Document {
    void accept(DocumentVisitor visitor);
}