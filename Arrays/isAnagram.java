public class isAnagram {

    public static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }

        int[] counts = new int[26];

        for (int i = 0; i < a.length(); i++) {
            counts[a.charAt(i) - 'a']++;
        }

        for (int i = 0; i < b.length(); i++) {
            counts[b.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (counts[i] != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("listen & silent -> " + isAnagram("listen", "silent"));
        System.out.println("rat & car -> " + isAnagram("rat", "car"));
        System.out.println("aab & abb -> " + isAnagram("aab", "abb"));
        System.out.println("empty & empty -> " + isAnagram("", ""));
    }
}

