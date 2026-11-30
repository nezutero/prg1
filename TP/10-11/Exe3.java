public class Exe3 {

    public static int[][] sommeRectangles(int[][] tab1, int[][] tab2) {
        int[][] result = new int[tab1.length][tab1[0].length];

        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                result[i][j] = tab1[i][j] + tab2[i][j];
            }
        }

        return result;
    }

    // copying one by one
    public static int[][] symetrieHorizontaleV1(int[][] tab) {
        int[][] result = new int[tab.length][tab[0].length];

        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                result[i][j] = tab[tab.length - 1 - i][j];
            }
        }

        return result;
    }

    // copying an entire row
    public static int[][] symetrieHorizontaleV2(int[][] tab) {
        int[][] result = new int[tab.length][];

        for (int i = 0; i < tab.length; i++) {
            // .clone -> to avoid shallow copying (copie superficielle)
            // when two references pointing to the same array in memory
            // Java doesn't copy the elements of the row:
            // it copies the reference to that row
            result[i] = tab[tab.length - 1 - i].clone();
        }

        return result;
    }

    public static int[][] symetrieVerticale(int[][] tab) {
        int[][] result = new int[tab.length][tab[0].length];

        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                result[i][j] = tab[i][tab[i].length - 1 - j];
            }
        }

        return result;
    }

    public static int[][] transpose(int[][] tab) {
        int[][] result = new int[tab[0].length][tab.length];

        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                result[j][i] = tab[i][j];
            }
        }

        return result;
    }

    public static int[][] rotation(int[][] tab) {
        int[][] result = new int[tab[0].length][tab.length];

        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                result[j][i] = tab[i][tab[i].length - 1 - j];
            }
        }

        return result;
    }

    public static void main(String[] args) {
    }

}
