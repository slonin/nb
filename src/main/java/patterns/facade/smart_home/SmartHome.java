package patterns.facade.smart_home;

public class SmartHome {
    private Light light;
    private AC ac;
    private SecuritySystem securitySystem;

    public SmartHome(Light light, AC ac, SecuritySystem securitySystem) {
        this.light = light;
        this.ac = ac;
        this.securitySystem = securitySystem;
    }

    public void lightOn() {
        light.on();
    }

    public void lightOff() {
        light.off();
    }

    public void acOn() {
        ac.on();
    }

    public void acOff() {
        ac.off();
    }

    public void securitySystemOn() {
        securitySystem.on();
    }

    public void securitySystemOff() {
        securitySystem.off();
    }

    public void leaveHome() {
        lightOff();
        acOff();
        securitySystemOn();
    }
}
