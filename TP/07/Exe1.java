public class Exe1 {

    public static void main(String[] args) {
        afficheNbreEtPlusUnIntervalle(-2, 5);
    }

    public static int PlusUn(int nbre) {
        return nbre + 1;
    }

    public static void affichePlusUn(int nbre, boolean aLaLigne) {
        System.out.print("La valeur du nombre est " + nbre + 1);
        if (aLaLigne) {
            System.out.println();
        }
    }

    public static void afficheNbreEtPlusUn(int nbre) {
        System.out.printf("La valeur du nombre est %d, la valeur du nombre suivant est %d", nbre, nbre + 1);
        System.out.println();
    }

    public static void afficheNbreEtPlusUnIntervalle(int valMin, int valMax) {
        if (valMax < valMax) {
            System.err.println("[E] valMin doit etre plus petit que valMax !");
            return;
        }
        int nbElem = valMax - valMin + 1;
        int[] arr = new int[nbElem];

        for (int i = 0; i < nbElem; i++) {
            arr[i] = valMin + i;
        }

        for (int i = 0; i < nbElem - 1; i++) {
            System.out.printf(
                    "La valeur du nombre est %d, la valeur du nombre suivant est %d",
                    arr[i], arr[i + 1]);

            System.out.println();
        }
    }
}
