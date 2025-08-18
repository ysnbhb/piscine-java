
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

    public void attack(Character c) {
        c.takeDamage(7);
    }

    public void takeDamage(int damage) {
        double d = damage * 0.8;
        sumHealth((int) Math.round(d));
    }
}
