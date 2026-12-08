package patterns.factory_method.transport;

public class BicycleFactory extends TransportFactory {
    @Override
    Transport createTransport() {
        return new Bicycle();
    }
}
