package patterns.adapter.speed_converter;

public class MilesToKilometersAdapter implements Distance {
    private Miles miles;

    public MilesToKilometersAdapter(Miles miles) {
        this.miles = miles;
    }

    @Override
    public double value() {
        return miles.value() * 1.6093;
    }
}
