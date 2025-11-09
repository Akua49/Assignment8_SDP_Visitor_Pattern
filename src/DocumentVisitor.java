// Visitor interface - declares visit methods for each document type.
// This is the core of Visitor pattern - defines operations that can be performed.
// Each new operation requires implementing this interface

public interface DocumentVisitor {
    void visit(TextDocument textDoc);
    void visit(SpreadsheetDocument sheetDoc);
    void visit(PDFDocument pdfDoc);
}