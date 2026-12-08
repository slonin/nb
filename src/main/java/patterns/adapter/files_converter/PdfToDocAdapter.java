package patterns.adapter.files_converter;

public class PdfToDocAdapter implements DocumentProcessor {
    private PdfProcessor pdf;

    public PdfToDocAdapter(PdfProcessor pdf) {
        this.pdf = pdf;
    }

    private String convertToDoc(String pdfResult) {
        return "DOC-представление: " + pdfResult;
    }

    public String process() {
        String pdfResult = pdf.process();
        return convertToDoc(pdfResult);
    }
}
