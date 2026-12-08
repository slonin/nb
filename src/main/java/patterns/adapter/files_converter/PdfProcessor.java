package patterns.adapter.files_converter;

public class PdfProcessor implements DocumentProcessor {
    @Override
    public String process() {
        System.out.println("PDF-файл обрабатывается");
        return "PDF-файл обработан";
    }
}
