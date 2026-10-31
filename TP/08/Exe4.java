public class Exe4 {
    public static void main(String args[]) {
        int[] myTab = new int[] { 1, 0, 6, 8, 6, 9, 2, 2, 6 };
        printArray(myTab);
        printArray(echangeParCopie(myTab, 8, 9));
        printArray(echangeSurPlace(myTab, 8, 9));
        Exe2.afficheTableauInt(echangeParCopie(myTab, 8, 9));
        Exe2.afficheTableauInt(echangeSurPlace(myTab, 8, 9));
    }

    public static int[] echangeParCopie(int[] tab, int i, int j) {
        int[] result = new int[tab.length];
        for (int k = 0; k < result.length; k++) {
            if (tab[k] == i) {
                result[k] = j;
            } else if (tab[k] == j) {
                result[k] = i;
            } else {
                result[k] = tab[k];
            }
        }
        return result;
    }

    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static int[] echangeSurPlace(int[] tab, int i, int j) {
        for (int k = 0; k < tab.length; k++) {
            if (tab[k] == i) {
                tab[k] = j;
            } else if (tab[k] == j) {
                tab[k] = i;
            }
        }
        return tab;
    }
}
