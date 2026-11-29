public class Exe4 {

    public static int nombreDeMultiples(int[] arr, int n) {
        int nMult = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % n == 0) {
                nMult++;
            }
        }
        return nMult;
    }

    public static int nombreDeNombresPairs(int[] arr) {
        return nombreDeMultiples(arr, 2);
    }

    public static int nombreDeNombresImpairs(int[] arr) {
        return arr.length - nombreDeNombresPairs(arr);
    }

    public static int nombreDeNombres(int[] arr) {
        return nombreDeMultiples(arr, 2);
    }

    public static int[] triParite(int[] arr) {
        int[] arrEven = new int[nombreDeNombresPairs(arr)];
        int[] arrOdd = new int[nombreDeNombresImpairs(arr)];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                arrEven[i] = arr[i];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                arrOdd[i] = arr[i];
            }
        }
        return concatenation(arrEven, arrOdd);
    }

    public static void triPariteEnPlace(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        int temp;
        while (start < end) {
            if (arr[start] % 2 == 0) {
                start++;
            } else if (arr[end] % 2 != 0) {
                end--;
            } else {
                temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                start++;
                end--;
            }
        }
    }

    public static void triMultipleDe3EnPlace(int[] arr) {
        int start = 0;
        int i = 0;
        int end = arr.length - 1;
        int temp;
        while (i < end) {
            if (arr[i] % 3 == 0) {
                temp = arr[i];
                arr[i] = arr[start];
                arr[start] = temp;

                start++;
                i++;
            } else if (arr[i] % 3 == 1) {
                i++;
            } else {
                temp = arr[i];
                arr[i] = arr[end];
                arr[end] = temp;

                end--;
            }
        }
    }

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

    public static void main(String[] args) {
        int[] arr1 = new int[] { 1, 8, 6, 4, 5, 1, 3, 5, 2 };
        int[] arr2 = new int[] { 0, 7, 4, 0, 0, 10, 30, 50, 20 };

        printArray(triPariteEnPlace(arr1));

    }
}
