public class Exe2 {
    public static void main(String[] args) {
    }

    public static int plusNversion1(int nbre, int increment) {
        for (int i = 1; i <= increment; i++) {
            nbre = Exe1.PlusUn(nbre);
        }
        return nbre;
    }

    public static int plusNversion2(int nbre, int increment) {
        return nbre + increment;
    }
}
