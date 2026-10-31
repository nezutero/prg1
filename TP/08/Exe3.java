public class Exe3 {
    public static void main(String args[]) {
        int[] myTab = new int[] { 1, 0, 6, 8, 6, 9, 2, 2, 6 };
        System.out.println(premiereOccurrence(myTab, 6));
        System.out.println(derniereOccurrence(myTab, 6));
    }

    public static int nombreOccurrences(int[] tab, int a) {
        int result = 0;
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == a) {
                result += 1;
            }
        }
        return result;
    }

    public static int premiereOccurrence(int[] tab, int a) {
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == a) {
                return i;
            }
        }
        return -1;
    }

    public static int derniereOccurrence(int[] tab, int a) {
        int result = 0;
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == a) {
                result = i;
            }
        }
        return result;
    }

}
