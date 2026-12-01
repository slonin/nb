package patterns.adapter.files_converter;

public class Main {
    static void main() {
        PdfProcessor pdf = new PdfProcessor();

        PdfToDocAdapter adapter = new PdfToDocAdapter(pdf);
        System.out.println(adapter.process());
    }
}
