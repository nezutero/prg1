public class Exe3 {
    // 3.a
    public static String minusculeChaine(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            result += Character.toLowerCase(s.charAt(i));
        }

        return result;
    }

    public static String majusculeChaine(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            result += Character.toUpperCase(s.charAt(i));
        }

        return result;
    }

    // 3.b
    public static String majusculeDebut(String s) {
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i - 1) == ' ') {
                result += Character.toUpperCase(s.charAt(i));
            } else {
                result += Character.toLowerCase(s.charAt(i));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        minusculeChaine("l’eXamen ne sera pas TROP dur");
        System.out.println(majusculeDebut("l’eXamen ne sera pas TROP dur"));
    }
}
