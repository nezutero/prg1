public class Exe5 {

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
