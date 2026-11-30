public class Exe2 {
    public static boolean estRectangle(int[][] tab) {
        for (int i = 0; i < tab.length; i++) {
            if (tab[0].length != tab[i].length) {
                return false;
            }
        }
        return true;
    }

    public static boolean[] fillArr(int[][] tab) {
        boolean[] result = new boolean[tab.length * tab[0].length];
        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                result[tab[i][j]] = true;
            }
        }
        return result;
    }

    public static boolean estNormal(int[][] tab) {
        if (!estRectangle(tab)) {
            return false;
        }

        if (tab.length == 0 || tab[0].length == 0) {
            return false;
        }

        int total = tab.length * tab[0].length;
        boolean[] vu = new boolean[total + 1];

        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                int val = tab[i][j];

                if (val > total || val < 1) {
                    return false;
                }

                if (vu[val]) {
                    return false;
                }

                vu[val] = true;
            }
        }

        return true;
    }

    public static void main(String[] args) {
    }
}
