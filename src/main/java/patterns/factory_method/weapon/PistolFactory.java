package patterns.factory_method.weapon;

public class PistolFactory extends WeaponFactory {
    @Override
    Weapon createWeapon() {
        return new Pistol();
    }
}
