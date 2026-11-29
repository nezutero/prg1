public class Exe3 {

    public static int[] concatenation(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i];
        }
        for (int i = 0; i < arr2.length; i++) {
            result[arr1.length + i] = arr2[i];
        }
        return result;
    }

    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length - 1) {
                System.out.print(arr[i] + ", ");
            } else {
                System.out.print(arr[i]);
            }
        }
        System.out.println("]");
    }

    public static int[] fusion(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = arr1[i];
            result[i + 1] = arr2[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = new int[] { 1, 8, 6, 4, 5, 1, 3, 5, 2 };
        int[] arr2 = new int[] { 0, 7, 4, 0, 0, 10, 30, 50, 20 };

        printArray(concatenation(arr1, arr2));
    }
}
