package patterns.abstract_factory.furniture;

public class ModernChair implements Chair {
    @Override
    public void fold() {
        System.out.println("Modern chair folds");
    }
}
