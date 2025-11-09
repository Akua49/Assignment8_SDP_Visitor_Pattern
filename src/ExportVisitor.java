// Concrete visitor for exporting documents.
// Implements export logic for each document type in one centralized place.
// This separates export concerns from document classes themselves

public class ExportVisitor implements DocumentVisitor {

    // Export implementation for text documents
    @Override
    public void visit(TextDocument textDoc) {
        System.out.println("Exporting Text: " + textDoc.getContent());
    }

    // Export implementation for spreadsheets
    @Override
    public void visit(SpreadsheetDocument sheetDoc) {
        System.out.println("Exporting Sheet: " + sheetDoc.getRows() + "x" + sheetDoc.getCols());
    }

    // Export implementation for PDFs
    @Override
    public void visit(PDFDocument pdfDoc) {
        System.out.println("Exporting PDF: " + pdfDoc.getTitle());
    }
}