
public class main {

    public static void main(String[] args) {
        String r = """
                ------------------------------------------
                Nobody's fighting right now !
                ------------------------------------------
                """;
        String a = Character.printStatus();
        System.err.println(a.equals(r));
        System.err.println(a);
        System.err.println(r);
    }
}
