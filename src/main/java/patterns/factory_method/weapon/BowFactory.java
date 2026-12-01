package patterns.factory_method.weapon;

public class BowFactory extends WeaponFactory {
    @Override
    Weapon createWeapon() {
        return new Bow();
    }
}
