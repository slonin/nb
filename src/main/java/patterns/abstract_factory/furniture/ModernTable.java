package patterns.abstract_factory.furniture;

public class ModernTable implements Table {
    @Override
    public void fold() {
        System.out.println("Modern table folds");
    }
}
