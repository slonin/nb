package patterns.abstract_factory.ui_elements;

public class WindowsMenu implements Menu {
    @Override
    public void render() {
        System.out.println("Rendering WindowsMenu");
    }
}
