
public class CleanExtract {

    public static String extract(String s) {
        String[] res = s.split("\\|");
        if (res.length == 0) {
            return s;
        }
        String finale = clean(res[0]);
        for (int i = 1; i < res.length; i++) {
            String r = res[i].trim();
            if (r.startsWith(".")) {
                finale += clean(r);
            } else {
                String[] all = r.split(" ");
                for (String elem : all) {
                    if (elem.startsWith(".")) {
                        finale += clean(elem) + " ";
                    }
                }
            }
        }
        return finale;
    }

    static String clean(String s) {
        s = s.trim();
        if (s.endsWith(".")) {
            s = s.substring(0, s.length() - 1);
        }
        if (s.startsWith(".")) {
            s = s.substring(1, s.length());
        }

        // for (String elem : s.chars()) {
        // }
        return s;
    }
}
