package patterns.facade.door;

public class DoorFacade {
    private DoorOpen doorOpen;
    private DoorClose doorClose;
    private DoorLock doorLock;

    public DoorFacade(DoorOpen doorOpen, DoorClose doorClose, DoorLock doorLock) {
        this.doorOpen = doorOpen;
        this.doorClose = doorClose;
        this.doorLock = doorLock;
    }

    public void open() {
        doorOpen.open();
    }

    public void close() {
        doorClose.close();
    }

    public void lock() {
        doorLock.lock();
    }

    public void closeAndLock() {
        close();
        lock();
    }
}
