public class CleanExtract {

    public static String extract(String s) {
        System.out.println(s);
        String[] res = s.split("\\|");
        if (res.length <= 1) {
            return clean(s.trim());
        }

        StringBuilder finale = new StringBuilder(clean(res[0].trim()));

        for (int i = 1; i < res.length; i++) {
            String r = res[i].trim();
            if (r.startsWith(".")) {
                finale.append(clean(r));
            } else {
                String[] all = r.split(" ");
                for (String elem : all) {
                    if (elem.startsWith(".")) {
                        finale.append(" ").append(clean(elem));
                    }
                }
            }
        }

        String result = finale.toString();

        // Remove leading dot if present
        if (result.startsWith(".")) {
            result = result.substring(1);
        }

        // Replace multiple spaces with a single space and trim
        return result.replaceAll("\\s+", " ").trim();
    }

    static String clean(String s) {
        if (s.endsWith(".")) {
            s = s.substring(0, s.length() - 1);
        }
        if (s.startsWith(".")) {
            s = s.substring(1);
        }
        return s;
    }
}
