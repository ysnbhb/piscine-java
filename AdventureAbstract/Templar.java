
public class Templar extends Character implements Healer, Tank {

    private final int healCapacity, shield;

    public Templar(String name, int maxHealth, int healCapacity, int shield) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character character) {
        character.addToHealth(healCapacity);
    }

    public int getShield() {
        return shield;
    }

    public String toString() {
        int currentHealth = getCurrentHealth();
        if (currentHealth != 0) {
            return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.", getName(), currentHealth, healCapacity, shield);
        } else {
            return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.", getName(), shield, healCapacity);
        }
    }

    public void attack(Character c) {
        heal(this);
        c.takeDamage(6);
    }

    public void takeDamage(int damage) {
        int d = Math.max(0, damage - shield);
        sumHealth(d);
    }
}
