import java.util.Arrays;

public class L32A1 {

    public static int traverse(int[] arr, int ind){
        int min = arr[ind];

        for (int i = 0; i < arr.length; i++){
            if (arr[i] < arr[ind]){
                min = arr[i];
            }
        }

        return min;
    }

    public static boolean checkOrder(int[] arr){
        boolean check = true;

        for (int i = 0; i < arr.length; i = i+2){
            if (arr[i] > arr[i+1]){
                check = false;
                return check;
            }
        }

        return check;
    }

    public static int[] selectionSort(int[] arr, int ind){
        /*if (ind == arr.length){
            selectionSort(arr, 0);
        }*/

        if (ind == arr.length){
            return arr;
        }

        int min = L32A1.traverse(arr, ind);

        arr[ind] = min;

        selectionSort(arr, ind++);

        return arr;
    }

    public static void main(String[] args) {
        int[] array = {4,7,5,3,2,1};

        int[] result = L32A1.selectionSort(array,0);

        System.out.println(Arrays.toString(result));
    }
}
