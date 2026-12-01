package patterns.abstract_factory.ui_elements;

public class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering WindowsButton");
    }
}
