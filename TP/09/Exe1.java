public class Exe1 {
    public static int[] miroirCopie(int[] tab) {
        int[] result = new int[tab.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = tab[result.length - i - 1];
        }
        return result;
    }

    public static int[] miroirEnPlace(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int tmp = arr[left];
            arr[left] = arr[right];
            arr[right] = tmp;

            left++;
            right--;
        }
        return arr;
    }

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

    public static void main(String[] args) {
        int[] arr1 = new int[] { 10, 11, 12, 13, 14, 15 };
        int[] arr2 = new int[] { 2, 5, 1, 9, 5, 2, 0 };
        printArray(miroirCopie(arr1));
        printArray(miroirEnPlace(arr2));
    }
}
