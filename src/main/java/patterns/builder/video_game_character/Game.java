package patterns.builder.video_game_character;

public class Game {
    static void main() {
        GameCharacter khight = new GameCharacter.CharacterBuilder("Arthur").damage(50).build();
        System.out.println(khight);
    }
}
