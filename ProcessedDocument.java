public class ProcessedDocument {
    public static void main(String[] args) {
        DocumentRegistry registry = new DocumentRegistry();

        System.out.println();

        Document pdf = registry.getPdfPrototype();
        pdf.open();
        System.out.println(pdf.getType());

        System.out.println();

        Document text = registry.getTextPrototype();
        text.open();
        System.out.println(text.getType());

        System.out.println();

        Document sheet = registry.getSpreadsheetPrototype();
        sheet.open();
        System.out.println(sheet.getType());

        System.out.println();

        Document pdf2 = registry.createPdf("summary_report.pdf", "Acme Corp", 30);
        pdf2.open();
    }
}
