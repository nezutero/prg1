public class Exe4 {
    // 4.a
    public static int comptageMots(String s) {
        int mots = 0;
        int longueur = 0;

        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))) {
                longueur++;
            } else {
                if (longueur == 2) {
                    mots++;
                }
                longueur = 0;
            }
        }

        if (longueur == 2) {
            mots++;
        }

        return mots;
    }

    // 4.b
    public static int comptageMotsLongueurEnParam(String s, int n) {
        int mots = 0;
        int longueur = 0;

        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))) {
                longueur++;
            } else {
                if (longueur == 2) {
                    mots++;
                }
                longueur = 0;
            }
        }

        if (longueur == n) {
            mots++;
        }

        return mots;
    }

    public static void main(String[] args) {
        System.out.println(comptageMots("Le si et le la en cle de fa"));
        System.out.println(comptageMotsLongueurEnParam("Le si et le la en cle de fa", 2));
    }
}
