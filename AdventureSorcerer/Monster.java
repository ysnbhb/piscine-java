
public class Monster extends Character {

    public Monster(String name, int maxHealth) {
        super(name, maxHealth);
    }

    @Override
    public String toString() {
        int health = this.getCurrentHealth();
        if (health == 0) {
            return String.format("%s is a monster and is dead", this.getName());
        }
        return String.format("%s is a monster with %d HP", this.getName(), health);
    }
}
