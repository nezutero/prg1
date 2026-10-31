public class Exe5 {
    public static void main(String args[]) {
        int[] myTab = new int[] { 1, 0, 6, 8, 6, 9, 2, 2, 6 };
        int[] myOtherTab = new int[] { 1, 2, 3, 2, 1, 0, 6, 8, 6, 9, 2, 2, 6 };
        Exe2.afficheTableauInt(myTab);
        Exe2.afficheTableauInt(remplaceEnPlace(myTab, 1, 2));
        Exe2.afficheTableauInt(remplaceParCopie(myOtherTab, 1, 2));
    }

    public static int[] remplaceEnPlace(int[] tab, int a, int b) {
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == a) {
                tab[i] = b;
            } else if (tab[i] == b) {
                tab[i] = a;
            }
        }
        return tab;
    }

    public static int[] remplaceParCopie(int[] tab, int a, int b) {
        int[] result = new int[tab.length];
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == a) {
                result[i] = b;
            } else if (tab[i] == b) {
                result[i] = a;
            } else {
                result[i] = tab[i];
            }
        }
        return result;
    }
}
