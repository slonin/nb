package patterns.abstract_factory.furniture;

public class ClassicTable implements Table {
    @Override
    public void fold() {
        System.out.println("Classic table folds");
    }
}
