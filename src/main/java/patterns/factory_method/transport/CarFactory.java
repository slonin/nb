package patterns.factory_method.transport;

public class CarFactory extends TransportFactory {
    @Override
    Transport createTransport() {
        return new Car();
    }
}
