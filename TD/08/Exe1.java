public class Exe1 {
    public static int[] initTableau(int n) {
        int[] arr = new int[n];
        return arr;
    }

    public static int[] copiePlate(int[] arr) {
        int[] newArr = new int[arr.length];
        for (int i = 0; i < newArr.length; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
    }

    // Que devrait-on modifier dans les fonctions précédentes pour
    // fonctionner avec des tableaux de nombres à virgule ?
    // -> return type, arg type

    public static void main(String[] args) {
    }
}
