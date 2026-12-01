package patterns.builder.video_game_character;

public class GameCharacter {
    private String name;
    private int health;
    private int damage;
    private int shield;
    private int mana;

    private GameCharacter(CharacterBuilder builder) {
        this.name = builder.name;
        this.health = builder.health;
        this.damage = builder.damage;
        this.shield = builder.shield;
        this.mana = builder.mana;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public int getShield() {
        return shield;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public String toString() {
        return "GameCharacter{" +
                "name='" + name + '\'' +
                ", health=" + health +
                ", damage=" + damage +
                ", shield=" + shield +
                ", mana=" + mana +
                '}';
    }

    static class CharacterBuilder {
        private String name;
        private int health = 100;
        private int damage = 10;
        private int shield = 100;
        private int mana = 100;

        public CharacterBuilder(String name) {
            this.name = name;
        }

        public CharacterBuilder health(int value) {
            this.health = value;
            return this;
        }

        public CharacterBuilder damage(int value) {
            this.damage = value;
            return this;
        }

        public CharacterBuilder shield(int value) {
            this.shield = value;
            return this;
        }

        public CharacterBuilder mana(int value) {
            this.mana = value;
            return this;
        }

        public GameCharacter build() {
            return new GameCharacter(this);
        }
    }
}
