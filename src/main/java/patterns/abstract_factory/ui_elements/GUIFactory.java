package patterns.abstract_factory.ui_elements;

public interface GUIFactory {
    Button renderButton();

    Window renderWindow();

    Menu renderMenu();
}
