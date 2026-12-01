package patterns.factory_method.transport;

public class Bicycle implements Transport {
    @Override
    public void move() {
        System.out.println("Bicycle is moving");
    }
}
