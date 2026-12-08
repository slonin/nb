package patterns.abstract_factory.ui_elements;

public class MacOsFactory implements GUIFactory {
    @Override
    public Button renderButton() {
        return new MacOsButton();
    }

    @Override
    public Window renderWindow() {
        return new MacOsWindow();
    }

    @Override
    public Menu renderMenu() {
        return new MacOsMenu();
    }
}
