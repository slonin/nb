package patterns.facade.smart_home;

public class AC implements Switchable {
    @Override
    public void on() {
        System.out.println("AC is on");
    }

    @Override
    public void off() {
        System.out.println("AC is off");
    }
}
