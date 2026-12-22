import java.util.Arrays;

public class INSERT {
    public static int[] insertionSort(int[] arr, int i) {
        if (arr.length <= 1 || i >= arr.length) {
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
        int[] res = INSERT.insertionSort(arr, 1);

        for (int i = 0; i < arr.length; i++){
            int e = arr[i];
            for (int k = 0; k < res.length; k++){
                if (res[k] == e){
                    System.out.println(e + " should be at index " + k);
                }
            }
        }
    }
}
