public class Exe5 {
    // La fonction n'est pas correcte pour toutes les chaînes de chiffres, car le
    // type int possède une capacité limitée. Si le nombre représenté dépasse
    // Integer.MAX_VALUE, un dépassement de capacité se produit. Pour remédier à ce
    // problème, on peut vérifier les dépassements de capacité ou utiliser un type
    // comme BigInteger.
    public static int conversionEntier(String s) {
        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            int digit = Character.getNumericValue(s.charAt(i));
            result = result * 10 + digit;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(conversionEntier("2147483647"));
    }
}
