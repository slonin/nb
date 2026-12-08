package patterns.abstract_factory.ui_elements;

public class MacOsWindow implements Window {
    @Override
    public void render() {
        System.out.println("Rendering MacOsWindow");
    }
}
