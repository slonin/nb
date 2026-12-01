package patterns.facade.smart_home;

public class Main {
    static void main() {
        SmartHome smartHome = new SmartHome(new Light(), new AC(), new SecuritySystem());
        smartHome.lightOn();
        smartHome.acOn();
        smartHome.leaveHome();
    }

}
