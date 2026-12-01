package patterns.adapter.speed_converter;

public class Main {
    static void main() {
        Miles miles = new Miles(100);

        MilesToKilometersAdapter kilometers = new MilesToKilometersAdapter(miles);
        System.out.println(kilometers.value());
    }
}
