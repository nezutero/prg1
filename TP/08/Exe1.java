public class Exe1 {
    // Q1 : la syntaxe par énumeration ne remplace pas les étapes de la définition
    // (déclaration,
    // création, initialisation) ; elle les fusionne dans une seule étape
    public static void main(String args[]) {
        char[] monTableau = new char[12];
        monTableau = new char[] { 'Y', 'o', 'u', 'p', 'i', '␣', '!', '␣', 'P', 'R', 'G', '1' };

        char[] monGrandTableau = new char[120];
        for (int i = 0; i < monGrandTableau.length; i++) {
            monGrandTableau[i] = '#';
        }

        System.out.println("Taille de monGrandTableau : " + monGrandTableau.length);
    }
}
