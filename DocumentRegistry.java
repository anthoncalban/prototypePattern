public class DocumentRegistry {
    private Document pdfPrototype;
    private Document textPrototype;
    private Document spreadsheetPrototype;

    public DocumentRegistry() {
        System.out.println("Creating a PDF Document prototype. //Executed in the constructor");
        pdfPrototype = new PdfDocument("annual_report_2024.pdf", "Acme Corp", 150);

        System.out.println("Creating a Text Document prototype. //Executed in the constructor");
        textPrototype = new TextDocument("meeting_notes.txt", "UTF-8", 250);

        System.out.println("Creating a Spreadsheet Document prototype. ///Executed in the constructor");
        spreadsheetPrototype = new SpreadsheetDocument("sales_data_q1.xlsx", 1000, 20);
    }

    public Document createPdf(String fileName, String author, int pages) {
        return new PdfDocument(fileName, author, pages);
    }

    public Document getPdfPrototype() {
        return pdfPrototype.clone();
    }

    public Document getTextPrototype() {
        return textPrototype.clone();
    }

    public Document getSpreadsheetPrototype() {
        return spreadsheetPrototype.clone();
    }
}
