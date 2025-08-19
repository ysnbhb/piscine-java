
import java.util.LinkedList;
import java.util.List;

abstract public class Character {

    private final int maxHealth;
    private int currentHealth;
    private final String name;
    private static List<Character> allCharacters = new LinkedList<>();
    private Weapon weapon;

    public Character(String name, int maxHealth) {
        this.maxHealth = maxHealth;
        this.name = name;
        this.currentHealth = this.maxHealth;
        add(this);
    }

    public Character(String name, int maxHealth, Weapon weapon) {
        this.maxHealth = maxHealth;
        this.name = name;
        this.currentHealth = this.maxHealth;
        this.weapon = weapon;
        add(this);
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void sumHealth(int damage) {
        this.currentHealth = Math.max(0, currentHealth - damage);
    }

    protected void setCurrentHealth(int currentHealth) {
        this.currentHealth = currentHealth;
    }

    public void addToHealth(int c) {
        this.currentHealth = Math.min(maxHealth, currentHealth + c);
    }

    public static void add(Character c) {
        allCharacters.add(c);
    }

    public static Character fight(Character c, Character d) {
        while (c.currentHealth != 0 && d.currentHealth != 0) {
            try {
                c.attack(d);
                d.attack(c);
            } catch (DeadCharacterException e) {
                e.printStackTrace();
            }
        }
        if (c.getCurrentHealth() > d.getCurrentHealth()) {
            return c;
        } else {
            return d;
        }
    }

    public static String printStatus() {
        String res = "------------------------------------------\n";
        if (allCharacters == null || allCharacters.isEmpty()) {
            res += "Nobody's fighting right now !\n";
            res += "------------------------------------------\n";
        } else {
            res += "Characters currently fighting :\n";
            for (Character elem : allCharacters) {
                res += " - " + elem.toString() + "\n";
            }
            res += "------------------------------------------\n";
        }
        return res;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        if (currentHealth <= 0) {
            return String.format("%s : KO", name);
        }
        return String.format("%s : %d/%d", name, currentHealth, maxHealth);
    }

    abstract public void takeDamage(int damage) throws DeadCharacterException;

    abstract public void attack(Character c) throws DeadCharacterException;
}
