package patterns.factory_method.weapon;

public class SwordFactory extends WeaponFactory {
    @Override
    Weapon createWeapon() {
        return new Sword();
    }
}
