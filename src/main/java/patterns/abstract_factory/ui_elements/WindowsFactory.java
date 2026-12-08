package patterns.abstract_factory.ui_elements;

public class WindowsFactory implements GUIFactory {
    @Override
    public Button renderButton() {
        return new WindowsButton();
    }

    @Override
    public Window renderWindow() {
        return new WindowsWindow();
    }

    @Override
    public Menu renderMenu() {
        return new WindowsMenu();
    }
}
