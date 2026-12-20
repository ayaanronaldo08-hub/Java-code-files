import java.util.Arrays;

public class L33A1 {
    public static int[] insertionSort(int[] arr, int i) {
        if (arr == null || arr.length <= 1 || i >= arr.length) {
            return arr;
        }

        int key = arr[i];
        int j = i - 1;

        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = key;

        return insertionSort(arr, i + 1);
    }

    public static void main(String[] args) {
        int[] arr = {6, 83, 444, 1, 0};
        System.out.println(Arrays.toString(insertionSort(arr, 1)));
    }
}