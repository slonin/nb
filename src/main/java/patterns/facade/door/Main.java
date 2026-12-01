package patterns.facade.door;

public class Main {
    static void main() {
        DoorFacade facade = new DoorFacade(new DoorOpen(), new DoorClose(), new DoorLock());
        facade.open();
        facade.closeAndLock();
    }
}
