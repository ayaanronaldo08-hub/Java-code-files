import java.util.Scanner;
import java.util.Arrays;

public class L35A1{
    public static void merge(int[] arr, int l, int m, int r){
        int n1 = m - l + 1;
        int n2 = r - m;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++){
            L[i] = arr[l + i];
        }

        for (int i = 0; i < n2; i++){
            R[i] = arr[m + 1 + i];
        }

        int j = 0;
        int k = 0;
        int i = l;

        while (j < n1 && k < n2){
            if (L[j] <= R[k]){
                arr[i] = L[j];
                j++;
            } else {
                arr[i] = R[k];
                k++;
            }
            i++;
        }

        while (j < n1){
            arr[i] = L[j];
            j++;
            i++;
        }

        while (k < n2){
            arr[i] = R[k];
            k++;
            i++;
        }
    }

    public static void sort(int[] arr, int l, int r){
        if (l < r){
            int m = l + (r - l) / 2;

            sort(arr, l, m);
            sort(arr, m + 1, r);

            merge(arr, l, m, r);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        sort(arr, 0, n - 1);
        System.out.println(Arrays.toString(arr));
    }
}
