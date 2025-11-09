// Another concrete visitor for counting words
// Shows how we can add new operations without touching document classes
// Each visitor encapsulates a single responsibility

public class WordCountVisitor implements DocumentVisitor {
    private int totalWords = 0;

    // Count actual words in text content
    @Override
    public void visit(TextDocument textDoc) {
        int words = textDoc.getContent().split("\\s+").length;
        totalWords += words;
        System.out.println("Text words: " + words);
    }

    // Spreadsheets don't have traditional word count
    @Override
    public void visit(SpreadsheetDocument sheetDoc) {
        System.out.println("Sheet words: N/A");
    }

    // PDF would need special text extraction
    @Override
    public void visit(PDFDocument pdfDoc) {
        System.out.println("PDF words: estimated");
    }

    public int getTotalWords() {
        return totalWords;
    }
}