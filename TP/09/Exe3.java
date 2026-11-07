public class Exe3 {
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
        System.out.println();
    }

    public static int[] bubbleSort(int[] arr) {
        int tmp;
        boolean swapped = false;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return arr;
    }

    public static int count(int[] arr, int note) {
        int counter = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == note) {
                counter++;
            }
        }
        return counter;
    }

    public static int[] histogramme(int[] arr) {
        int[] result = new int[21];
        for (int note = 0; note <= 20; note++) {
            result[note] = count(arr, note);
        }
        return result;
    }

    public static void afficheHistoVert(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i < 10) {
                System.out.print(i + "  ");
            } else if (i >= 10) {
                System.out.print(i + " ");
            }
            for (int j = 0; j < arr[i]; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static int findTheBiggestValue(int[] arr) {
        int biggest = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length - 1; j++) {
                if (arr[i] < arr[j]) {
                    biggest = arr[j];
                }
            }
        }
        return biggest;
    }
    
    // TODO
    public static void afficheHistoHoriz(int[] arr) {
        int biggest = findTheBiggestValue(arr);

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < biggest; j++) {
                if (arr[i] > 0) {
                    if (biggest - arr[i] > 0) {
                        System.out.print("*");
                    } else if (biggest - arr[i] == 0) {
                        System.out.print(" ");
                    }
                } else if (arr[i] == 0) {
                    System.out.print(" ");
                }
            }
            System.out.print(i + " ");
        }
        System.out.println();

    }

    public static void main(String[] args) {
        int[] notes = { 6, 11, 13, 16, 12, 8, 9, 7, 12, 9, 8, 10, 14, 11,
                9, 1, 6, 4, 19, 17, 12, 13, 4, 0, 5, 9, 10, 11 };
        // afficheHistoVert(histogramme(bubbleSort(notes)));
        afficheHistoHoriz(histogramme(bubbleSort(notes)));
    }
}
