public class ProcessedDocument {
    public static void main(String[] args) {
        DocumentRegistry registry = new DocumentRegistry();

        // Open the PDF prototype clone
        PdfDocument pdf = registry.createPdf();
        pdf.open();
        System.out.println(pdf);
        System.out.println();

        // Open the Text Document prototype clone
        TextDocument text = registry.createTextDocument();
        text.open();
        System.out.println(text);
        System.out.println();

        // Open the Spreadsheet prototype clone
        SpreadsheetDocument spreadsheet = registry.createSpreadsheet();
        spreadsheet.open();
        System.out.println(spreadsheet);
        System.out.println();

        // Clone PDF and modify for summary report (30 pages)
        PdfDocument summaryPdf = registry.createPdf();
        summaryPdf.setFileName("summary_report.pdf");
        summaryPdf.setPageCount(30);
        summaryPdf.open();
    }
}