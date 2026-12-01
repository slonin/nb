package patterns.adapter.files_converter;

public class DocProcessor implements DocumentProcessor {

    @Override
    public String process() {
        System.out.println("DOC-файл обрабатывается");
        return "DOC-файл обработан";
    }
}
