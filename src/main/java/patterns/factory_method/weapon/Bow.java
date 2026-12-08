package patterns.factory_method.weapon;

public class Bow implements Weapon {
    @Override
    public void attack() {
        System.out.println("Bow is shooting");
    }
}
