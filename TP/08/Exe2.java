public class Exe2 {
    public static void main(String args[]) {
        char[] monTableauChar = { 'Y', 'o', 'u', 'p', 'i', ' ', '!', ' ', 'P', 'R', 'G', '1' };
        int[] monTableauInt = { 53, -4, 12, 53, 21 };
        afficheTableauChar(monTableauChar);
        afficheTableauInt(monTableauInt);
    }

    public static void afficheTableauChar(char[] tableau) {
        String reference = tableau.getClass().getName() + "@" +
                Integer.toHexString(System.identityHashCode(tableau));

        System.out.print("Tableau : " + reference + " {");

        for (int i = 0; i < tableau.length; i++) {
            System.out.print("'" + tableau[i] + "'");
            if (i < tableau.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("}");
        System.out.println();
    }

    public static void afficheTableauInt(int[] tableau) {
        String reference = tableau.getClass().getName() + "@" +
                Integer.toHexString(System.identityHashCode(tableau));

        System.out.print("Tableau : " + reference + " {");

        for (int i = 0; i < tableau.length; i++) {
            System.out.print(tableau[i]);
            if (i < tableau.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("}");
        System.out.println();
    }

}
