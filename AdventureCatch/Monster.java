
public class Monster extends Character {

    private Weapon weapon;

    public Monster(String name, int maxHealth, Weapon weapon) {
        super(name, maxHealth);
        this.weapon = weapon;
    }

    @Override
    public String toString() {
        int health = this.getCurrentHealth();
        if (health == 0) {
            return String.format("%s is a monster and is dead%s", this.getName(), (weapon != null) ? String.format(". He has the weapon %s", (weapon.toString())) : "");
        }
        return String.format("%s is a monster with %d HP.%s", this.getName(), health, (weapon != null) ? String.format(" He has the weapon %s", (weapon.toString())) : "");
    }

    public void attack(Character c) throws DeadCharacterException {
        if (c.getCurrentHealth() == 0) {
            throw new DeadCharacterException(c);
        }
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        if (weapon != null) {
            c.takeDamage(weapon.getDamage());
        } else {
            c.takeDamage(7);
        }
    }

    public void takeDamage(int damage) throws DeadCharacterException {
        double d = damage * 0.8;
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        sumHealth((int) Math.round(d));
    }
}
