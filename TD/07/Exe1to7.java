public class Exe1to7 {
    public static double[] additionneValeursTableaux(double[] tab1, double[] tab2) {
        double[] newTab = new double[tab1.length];
        for (int i = 0; i < tab1.length; i++) {
            newTab[i] = tab1[i] + tab2[i];
        }
        return newTab;
    }

    public static void printArray(double[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void printArray(boolean[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static boolean[] compareValeursTableaux(double[] tab1, double[] tab2) {
        boolean[] newTab = new boolean[tab1.length];
        for (int i = 0; i < tab1.length; i++) {
            newTab[i] = tab1[i] <= tab2[i];
        }
        return newTab;
    }

    public static int plusGrand(int a, int b) {
        if (a < b) {
            return b;
        }
        return a;
    }

    public static int salaire(int hours) {
        int resultat = 0;
        if (hours > 35) {
            System.err.println("[ERR] Trop d'heures : " + hours + " > " + 35);
            return 1;
        }
        for (int i = 1; i <= hours; i++) {
            if (i <= 4) {
                resultat += 20;
            }
            if (i > 4 && i <= 8) {
                resultat += 25;
            }
            if (i > 8 && i <= 12) {
                resultat += 35;
            }
            if (i > 12 && i <= 19) {
                resultat += 50;
            }
            if (i > 19) {
                resultat += 100;
            }
            System.out.println(resultat);
        }

        return resultat;
    }

    public static void affichePremiereLigneDEnTete(int n) {
        System.out.print("x");
        for (int i = 1; i <= n; i++) {
            System.out.printf("%3d", i);
        }
        System.out.println();

    }

    public static void afficheKSurUneLigne(int k, int n) {
        System.out.print(k);
        for (int i = 1; i <= n; i++) {
            System.out.printf("%3d", k * i);
        }
        System.out.println();
    }

    public static void tableDeMultiplication(int n) {
        affichePremiereLigneDEnTete(n);
        for (int k = 1; k <= n; k++) {
            afficheKSurUneLigne(k, n);
        }
    }

    public static void main(String[] Args) {
        tableDeMultiplication(7);
    }
}
