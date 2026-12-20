import java.util.Arrays;
import java.util.Scanner;

public class selectionN {
    public static int selectionSort(int[] arr, int ind, int tar){
        if (ind >= arr.length - 1 || L32A1.checkOrder(arr)) {
            for (int i = 0; i < arr.length; i++){
                if (arr[i] == tar){
                    return i;
                }
            }

            return -1;
        }

        int min = L32A1.traverse(arr, ind);

        int temp = arr[ind];
        arr[ind] = arr[min];
        arr[min] = temp;


        return(selectionSort(arr, ++ind, tar));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements: ");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter target: ");
        int tar = sc.nextInt();

        int result = selectionN.selectionSort(arr, 0, tar);

        System.out.println("Index of target: " + result);
    }
}


