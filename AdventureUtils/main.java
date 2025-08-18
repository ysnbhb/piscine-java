
public class main {

    public static void main(String[] args) {
        // System.out.println(Character.printStatus());

        Character aragorn = new Character("Legolas", 20);
        Character uruk = new Character("Sephiroth", 8);
        Character sephiroth = new Character("Commandant Shepard", 18);

        String a = Character.printStatus();
        String res = """
                ------------------------------------------
                Characters currently fighting :
                 - Legolas : 20/20
                 - Sephiroth : KO
                 - Commandant Shepard : 18/18
                ------------------------------------------
                """;
//         String b = """
//         ------------------------------------------
// Characters currently fighting :
//  - Legolas : 20/20
//  - Sephiroth : KO
//  - Commandant Shepard : 18/18
// ------------------------------------------""";
        System.err.println(res);
        System.err.println(res.equals(a));
        System.err.println(a);
        Character winner = Character.fight(aragorn, uruk);

        // System.out.println(winner.toString());
        // System.out.println(Character.printStatus());
    }
}
