package patterns.abstract_factory.furniture;

public class ClassicChair implements Chair {
    @Override
    public void fold() {
        System.out.println("Classic chair folds");
    }
}
