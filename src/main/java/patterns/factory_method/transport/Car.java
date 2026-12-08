package patterns.factory_method.transport;

public class Car implements Transport {
    @Override
    public void move() {
        System.out.println("Car is moving");
    }
}
