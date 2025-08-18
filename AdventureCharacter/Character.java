
import java.util.LinkedList;
import java.util.List;

public class Character {

    private final int maxHealth;
    private int currentHealth;
    private final String name;
    private final static List<Character> allCharacters = new LinkedList<>();

    public Character(String name, int maxHealth) {
        this.maxHealth = maxHealth;
        this.name = name;
        this.currentHealth = this.maxHealth;
        allCharacters.add(this);
    }

    private void kill() {
        this.currentHealth = 0;
    }

    public static Character fight(Character c, Character d) {
        c.attack(d);
        if (d.getCurrentHealth() == 0) {
            return c;
        }
        System.err.println(d.toString());
        d.attack(c);
        if (c.getCurrentHealth() > d.getCurrentHealth()) {
            d.kill();
            return c;
        } else {
            c.kill();
            return d;
        }
    }

    public static String printStatus() {
        String res = "------------------------------------------\n";
        if (allCharacters == null || allCharacters.isEmpty()) {
            res += " Nobody 's fighting right now !\n";
            res += "------------------------------------------";
        } else {
            res += "Characters currently fighting :\n";
            for (Character elem : allCharacters) {
                res += " - " + elem.toString() + "\n";
            }
            res += "------------------------------------------";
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

    public void takeDamage(int damage) {
        if (currentHealth == 0 || damage > currentHealth) {
            damage = currentHealth;
        }
        currentHealth -= damage;
    }

    public void attack(Character c) {
        if (this.currentHealth < 0) {
            return;
        }
        c.takeDamage(9);
    }
}
