package patterns.abstract_factory.ui_elements;

public class WindowsWindow implements Window {
    @Override
    public void render() {
        System.out.println("Rendering WindowsWindow");
    }
}
