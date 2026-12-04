public class Exe1 {

    // 1.a
    public static int occurrences(String s, char c) {
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                result++;
            }
        }
        return result;
    }

    // 1.b
    // Un palindrome est une chaîne de caractères qui se lit
    // de façon identique de gauche à droite ou de droite à gauche,
    // comme par exemple "radar", "kayak" ou "ressasser".
    public static boolean estPalindrome(String s) {
        s = s.toLowerCase();
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static boolean estPalindromeRec(String s, int i, int j) {
        if (i >= j) {
            return true;
        }
        if (s.charAt(i) != s.charAt(j)) {
            return false;
        }
        return estPalindromeRec(s, i + 1, j - 1);
    }

    // 1.c
    public static String extraireFacteur(String s, int d, int f) {
        String result = "";
        for (int i = d; i <= f; i++) {
            result += s.charAt(i);
        }
        return result;
    }

    // 1.d
    public static String remplacer(String s, char c1, char c2) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c1) {
                result += c2;
            } else {
                result += s.charAt(i);
            }
        }
        return result;
    }

    // 1.e
    public static void enumererFacteurs(String s) {
        for (int taille = 1; taille <= s.length(); taille++) {
            for (int i = 0; i <= s.length() - taille; i++) {
                System.out.println(extraireFacteur(s, i, i + taille - 1));
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(occurrences("Bonjour", 'o'));
        System.out.println(extraireFacteur("Bonjour", 2, 5));
        System.out.println(remplacer("gramme", 'm', 'p'));
        enumererFacteurs("abcd");
    }

}
