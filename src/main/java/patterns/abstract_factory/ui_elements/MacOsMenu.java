package patterns.abstract_factory.ui_elements;

public class MacOsMenu implements Menu {
    @Override
    public void render() {
        System.out.println("Rendering MacOsMenu");
    }
}
