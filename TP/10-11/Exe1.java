public class Exe1 {

    public static boolean estRectangle(int[][] tab) {
        for (int i = 0; i < tab.length; i++) {
            if (tab[0].length != tab[i].length) {
                return false;
            }
        }
        return true;
    }

    public static int sommeLigne(int[][] tab, int numLigne) {
        int sum = 0;
        for (int i = 0; i < tab[numLigne].length; i++) {
            sum += tab[numLigne][i];
        }
        return sum;
    }

    public static boolean verifierLignes(int[][] tab) {
        int sumRef = sommeLigne(tab, 0);
        for (int i = 1; i < tab.length; i++) {
            if (sommeLigne(tab, i) != sumRef) {
                return false;
            }
        }
        return true;
    }

    public static int sommeColonne(int[][] tab, int numColonne) {
        int sum = 0;
        for (int i = 0; i < tab[0].length; i++) {
            sum += tab[i][numColonne];
        }
        return sum;
    }

    public static boolean verifierColonnes(int[][] tab) {
        int sumRef = sommeColonne(tab, 0);
        for (int i = 1; i < tab.length; i++) {
            if (sommeColonne(tab, i) != sumRef) {
                return false;
            }
        }
        return true;
    }

    public static boolean estMagique(int[][] tab) {
        return estRectangle(tab) && verifierLignes(tab) && verifierColonnes(tab);
    }

    public static void main(String[] args) {
    }

}
