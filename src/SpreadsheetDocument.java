// Spreadsheet document - another concrete element.
// Represents spreadsheet documents with rows and columns.
// Demonstrates how different document types can have different properties

public class SpreadsheetDocument implements Document {
    private int rows;
    private int cols;

    public SpreadsheetDocument(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    // Redirects to visitor's spreadsheet method
    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }
}