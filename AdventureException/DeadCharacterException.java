
public class DeadCharacterException extends Exception {

    private Character character;

    public DeadCharacterException(Character character) {
        this.character = character;
    }

    @Override
    public String getMessage() {
        if (character instanceof Sorcerer) {
            return String.format("The sorcerer %s is dead.", character.getName());

        } else if (character instanceof Templar) {
            return String.format("The templar %s is dead.", character.getName());
        } else if (character instanceof Monster) {
            return String.format("The monster %s is dead.", character.getName());
        } else {
            return "";
        }
    }
}
