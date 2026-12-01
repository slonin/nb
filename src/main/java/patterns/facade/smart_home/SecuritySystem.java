package patterns.facade.smart_home;

public class SecuritySystem implements Switchable {
    @Override
    public void on() {
        System.out.println("Security system is on");
    }

    @Override
    public void off() {
        System.out.println("Security system is off");
    }
}
