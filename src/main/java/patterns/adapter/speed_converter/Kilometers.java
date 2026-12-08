package patterns.adapter.speed_converter;

public class Kilometers implements Distance {
    private double value;

    public Kilometers(double value) {
        this.value = value;
    }

    @Override
    public double value() {
        return value;
    }
}
