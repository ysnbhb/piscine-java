
public class Templar extends Character implements Healer, Tank {

    private final int healCapacity, shield;
    private Weapon weapon;

    public Templar(String name, int maxHealth, int healCapacity, int shield, Weapon w) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.shield = shield;
        this.weapon = w;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character character) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        character.addToHealth(healCapacity);
    }

    public int getShield() {
        return shield;
    }

    public String toString() {
        int currentHealth = getCurrentHealth();
        if (currentHealth != 0) {
            return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d%s", getName(), currentHealth, healCapacity, shield, (weapon != null) ? String.format(". He has the weapon %s", (weapon.toString())) : "");
        } else {
            return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.%s", getName(), shield, healCapacity, (weapon != null) ? String.format(" He has the weapon %s", (weapon.toString())) : "");
        }
    }

    public void attack(Character c) throws DeadCharacterException {
        heal(this);
        if (c.getCurrentHealth() == 0) {
            throw new DeadCharacterException(c);
        }
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        if (weapon != null) {
            c.takeDamage(weapon.getDamage());
        } else {

            c.takeDamage(6);
        }
    }

    public void takeDamage(int damage) throws DeadCharacterException {
        int d = Math.max(0, damage - shield);
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        sumHealth(d);
    }
}
