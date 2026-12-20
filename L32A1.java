import java.util.Arrays;

public class L32A1 {

    public static int traverse(int[] arr, int ind){
        int index = ind;

        for (int i = ind+1; i < arr.length; i++){
            if (arr[i] < arr[index]){
                index = i;
            }
        }

        return index;
    }

    public static boolean checkOrder(int[] arr){
        boolean check = true;

        for (int i = 0; i < arr.length-1; i++){
            if (arr[i] > arr[i+1]){
                check = false;
                return check;
            }
        }

        return check;
    }

    public static int[] selectionSort(int[] arr, int ind){
        if (ind >= arr.length - 1 || L32A1.checkOrder(arr)) {
            return arr;
        }

        int min = L32A1.traverse(arr, ind);

        int temp = arr[ind];
        arr[ind] = arr[min];
        arr[min] = temp;


        selectionSort(arr, ++ind);

        return arr;
    }

    public static void main(String[] args) {
        int[] array = {4,7,5,3,2,1};

        int[] result = L32A1.selectionSort(array,0);

        System.out.println(Arrays.toString(result));
    }
}
