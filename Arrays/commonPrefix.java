public class commonPrefix {

    public static String commonPrefix(String[] words) {
        if (words == null || words.length == 0) {
            return "";
        }

        String first = words[0];
        char[] prefix = new char[first.length()];
        int len = 0;

        for (int i = 0; i < first.length(); i++) {
            char currentChar = first.charAt(i);

            for (int w = 1; w < words.length; w++) {
                if (i >= words[w].length() || words[w].charAt(i) != currentChar) {
                    return new String(prefix, 0, len);
                }
            }

            prefix[len] = currentChar;
            len++;
        }

        return new String(prefix, 0, len);
    }

    public static void main(String[] args) {
        System.out.println("flower/flow/flight -> \"" + commonPrefix(new String[] {"flower", "flow", "flight"}) + "\"");
        System.out.println("dog/racecar/car -> \"" + commonPrefix(new String[] {"dog", "racecar", "car"}) + "\"");
        System.out.println("alone -> \"" + commonPrefix(new String[] {"alone"}) + "\"");
        System.out.println("empty -> \"" + commonPrefix(new String[] {}) + "\"");
    }
}

