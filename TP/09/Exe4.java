public class Exe4 {

    public static int[][] nouveauTableau2D(int nbLignes, int nbColonnes) {
        int[][] result = new int[nbLignes][nbColonnes];
        for (int i = 0; i < nbLignes; i++) { // i represents the row (ligne).
            for (int j = 0; j < nbColonnes; j++) { // j represents the column (colonne).
                result[i][j] = 0; // result[i][j] accesses an individual element
            }
        }
        return result;
    }

    public static void afficheTableau2D(int[][] tab) {
        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                System.out.print(tab[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] nouvelleMatriceIdentite(int dimension) {
        int[][] result = new int[dimension][dimension];
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                if (i == j) {
                    result[i][j] = 1;
                } else {
                    result[i][j] = 0;
                }
            }
        }
        return result;
    }

    public static int donneValeurDansTableau2D(int[][] tab, int numLigne, int numColonne) {
        return tab[numLigne][numColonne];
    }

    public static void changeValeurDansTableau2D(int[][] tab, int numLigne, int numColonne, int nouvelleVal) {
        tab[numLigne][numColonne] = nouvelleVal;
    }

    public static int[] donneLigneTableau2D(int[][] tab, int numLigne) {
        int[] result = new int[tab[numLigne].length];

        for (int i = 0; i < tab[numLigne].length; i++) {
            result[i] = tab[numLigne][i];
        }

        return result;
    }

    public static int[] donneColonneTableau2D(int[][] tab, int numColonne) {
        int[] result = new int[tab.length];
        for (int i = 0; i < tab.length; i++) {
            result[i] = tab[i][numColonne];
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] tab = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        afficheTableau2D(tab);

        System.out.println();

        afficheTableau2D(nouvelleMatriceIdentite(10));
    }

}
