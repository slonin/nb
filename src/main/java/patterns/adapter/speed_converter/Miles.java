package patterns.adapter.speed_converter;

public class Miles implements Distance {
    private double value;

    public Miles(double value) {
        this.value = value;
    }

    @Override
    public double value() {
        return value;
    }
}
