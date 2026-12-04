public class Exe2 {
    // 2.a
    public static void afficheCaracteres() {
        for (int i = 30; i <= 127; i++) {
            System.out.println(i + " : " + (char) i);
        }
    }

    // 2.b
    public static void afficheAlphabet() {
        for (int i = 97; i <= 122; i++) {
            System.out.print((char) i);
        }

        System.out.println();

        for (int i = 65; i <= 90; i++) {
            System.out.print((char) i);
        }
        System.out.println();
    }

    public static void afficheAlphabetSimple() {
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.print(c);
        }

        System.out.println();

        for (char c = 'A'; c <= 'Z'; c++) {
            System.out.print(c);
        }
    }

    public static void main(String[] args) {
        // Certains caractères ne s'affichent pas normalement car ce sont des caractères
        // de contrôle. Ils ne représentent pas des symboles visibles, mais servent à
        // contrôler la transmission, la séparation ou le traitement des données. Dans
        // l'intervalle étudié, les codes 30, 31 et 127 correspondent à des caractères
        // de contrôle. Le code 32 correspond à l'espace.
        afficheCaracteres();

        // Les lettres majuscules correspondent aux codes décimaux de 65 à 90 inclus, et
        // les lettres minuscules aux codes de 97 à 122 inclus. Les codes sont contigus
        // au sein de chaque intervalle, mais les deux intervalles ne sont pas contigus
        // entre eux, car ils sont séparés par les caractères de codes 91 à 96.
        afficheAlphabet();
    }

}
