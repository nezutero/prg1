public class ExeMy1 {
    public static void main(String[] args) {
        int h = 5;
        for (int i = 1; i <= h; i++) {
            for (int j = 1; j <= h; j++) {
                if (i == 1 || i == h) {
                    System.out.print("*");
                } else if (i == j && i != 1 && j != h) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
