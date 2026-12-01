package patterns.factory_method.weapon;

public class Pistol implements Weapon {
    @Override
    public void attack() {
        System.out.println("Pistol is shooting");
    }
}
