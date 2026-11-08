public class Exe2 {
    public static int plusPetitElement(int[] arr) {
        int smallest = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (smallest > arr[i]) {
                smallest = arr[i];
            }
        }
        return smallest;
    }

    public static int positionPlusPetitElement(int[] arr) {
        int smallest = arr[0];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (smallest > arr[i]) {
                smallest = arr[i];
                index = i;
            }
        }
        return index;
    }

    public static int positionPlusPetitElementV2(int[] arr) {
        int smallest = arr[0];
        int index = 0;
        for (int i = 0; i <= arr.length; i++) {
            if (smallest > arr[i]) {
                smallest = arr[i];
                index = i;
            }
        }
        return index;
    }

    public static int secondPlusPetit(int[] arr) {
        int indexSmallest = positionPlusPetitElement(arr);
        int secondSmallest;
        // int secondSmallest = Integer.MAX_VALUE;

        if (indexSmallest == 0) {
            secondSmallest = arr[1];
        } else {
            secondSmallest = arr[0];
        }

        for (int i = 0; i < arr.length; i++) {
            if (indexSmallest != i && arr[i] < secondSmallest) {
                secondSmallest = arr[i];
            }
        }

        return secondSmallest;
    }

    public static int secondPlusPetitV2(int[] arr) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < secondSmallest) {
                secondSmallest = arr[i];
            }
        }
        return secondSmallest;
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

    public static int secondPlusPetitV3(int[] arr) {
        int[] sorted = new int[arr.length];
        sorted = bubbleSort(arr);
        return sorted[1];
    }

    public static void main(String[] args) {
        System.out.println(plusPetitElement(new int[] { 5, 2, 8, 2, 7 })); // expected 2
        System.out.println(positionPlusPetitElement(new int[] { 5, 2, 8, 2, 7 })); // expected 1
        System.out.println(positionPlusPetitElement(new int[] { -5, -1, 3 })); // expected 0
        System.out.println(plusPetitElement(new int[] { 7 })); // expected 7

        System.out.println("---");

        System.out.println(secondPlusPetit(new int[] { 5, 2, 8, 3, 7 })); // expected 3
        System.out.println(secondPlusPetit(new int[] { 5, 2, 8, 1 })); // expected 2
        System.out.println(secondPlusPetit(new int[] { 1, 5, 3, 4 })); // expected 3
        System.out.println(secondPlusPetit(new int[] { 3, 2, 1 })); // expected 2

        System.out.println("---");

        System.out.println(secondPlusPetitV2(new int[] { 5, 2, 8, 3, 7 })); // expected 3
        System.out.println(secondPlusPetitV2(new int[] { 5, 2, 8, 1 })); // expected 2
        System.out.println(secondPlusPetitV2(new int[] { 1, 5, 3, 4 })); // expected 3
        System.out.println(secondPlusPetitV2(new int[] { 3, 2, 1 })); // expected 2
    }
}
