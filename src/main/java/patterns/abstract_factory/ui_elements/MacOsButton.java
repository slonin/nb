package patterns.abstract_factory.ui_elements;

public class MacOsButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering MacOsButton");
    }
}
