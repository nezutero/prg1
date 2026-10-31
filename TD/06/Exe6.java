public class Exe6 {
    public static void main(String[] args) {
    }

    public static int nombreDeChiffres(int n) {
        int resultat = 1;
        int nbCourant = n;
        while (nbCourant >= 10) {
            nbCourant = nbCourant / 10;
            resultat++;
        }
        return resultat;
    }

    public static boolean estComposeDeChiffresImpairs(int n) {
        int nbCourant = n;
        while (nbCourant > 0) {
            int lastDigit = nbCourant % 10;
            if (lastDigit % 2 == 0) {
                return false;
            }
            nbCourant = nbCourant / 10;
        }
        return true;
    }
}
