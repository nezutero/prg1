public class Exe1 {
    // Q1 : la syntaxe par énumeration ne remplace pas les étapes de la définition
    // (déclaration,
    // création, initialisation) ; elle les fusionne dans une seule étape
    public static void main(String args[]) {
        char[] monTableau = new char[12];
        monTableau[0] = 'Y';
        monTableau[1] = 'o';
        monTableau[2] = 'u';
        monTableau[3] = 'p';
        monTableau[4] = 'i';
        monTableau[5] = ' ';
        monTableau[6] = '!';
        monTableau[7] = ' ';
        monTableau[8] = 'P';
        monTableau[9] = 'R';
        monTableau[10] = 'G';
        monTableau[11] = '1';

        char[] monGrandTableau = new char[120];
        for (int i = 0; i < monGrandTableau.length; i++) {
            monGrandTableau[i] = '#';
        }

        System.out.println("Taille de monGrandTableau : " + monGrandTableau.length);
    }
}
