
public class Sorcerer extends Character implements Healer {

    private final int healCapacity;
    private Weapon weapon;

    public Sorcerer(String name, int maxHealth, int healCapacity, Weapon weapon) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.weapon = weapon;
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

    public String toString() {
        if (getCurrentHealth() != 0) {
            return String.format("%s is a sorcerer with %d HP. It can heal %s HP.%s", getName(), getCurrentHealth(), healCapacity, (weapon != null) ? String.format(" He has the weapon %s", (weapon.toString())) : "");
        } else {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.%s", getName(), healCapacity, (weapon != null) ? String.format(" He has the weapon %s", (weapon.toString())) : "");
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
            c.takeDamage(10);
        }
    }

    public void takeDamage(int damage) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        sumHealth(damage);
    }
}
