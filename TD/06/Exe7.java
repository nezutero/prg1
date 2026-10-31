public class Exe7 {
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

    public static int nombreDeChiffresImpairs(int n) {
        int resultat = 0;
        int nbCourant = n;
        while (nbCourant > 0) {
            int lastDigit = nbCourant % 10;
            if (lastDigit % 2 != 0) {
                resultat++;
            }
            nbCourant = nbCourant / 10;
        }
        return resultat;
    }

    public static double proportionDeChiffresImpairsV1(int n) {
        return (double) nombreDeChiffresImpairs(n) / nombreDeChiffres(n);
    }

    public static double proportionDeChiffresImpairsV2(int n) {
        int totalDigits = 0;
        int oddDigits = 0;
        int nbCourant = n;
        while (nbCourant > 0) {
            int lastDigit = nbCourant % 10;
            totalDigits++;
            if (lastDigit % 2 != 0) {
                oddDigits++;
            }
            nbCourant = nbCourant / 10;
        }
        return (double) oddDigits / totalDigits;
    }

    public static double analyseDeChiffresImpairsV3(int n, boolean normalise) {
        int totalDigits = 0;
        int oddDigits = 0;
        int nbCourant = n;
        while (nbCourant > 0) {
            int lastDigit = nbCourant % 10;
            totalDigits++;
            if (lastDigit % 2 != 0) {
                oddDigits++;
            }
            nbCourant = nbCourant / 10;
        }

        if (normalise) {
            return (double) oddDigits / totalDigits;
        } else {
            return (double) totalDigits;
        }
    }

    public static void main(String[] args) {
        System.out.printf("V2 - 539 : %.3f%n", proportionDeChiffresImpairsV2(539)); // 0.667
        System.out.printf("V2 - 549 : %.3f%n", proportionDeChiffresImpairsV2(549)); // 0.667
        System.out.printf("V2 - 73 : %.3f%n", proportionDeChiffresImpairsV2(73)); // 1.000

    }
}
