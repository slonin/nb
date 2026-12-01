package patterns.factory_method.weapon;

public class Sword implements Weapon {
    @Override
    public void attack() {
        System.out.println("Sword is attacking");
    }
}
