import java.util.Scanner;
import java.util.Arrays;

public class L35A1{
    public static int[] merge(int[] arr, int l, int m, int r){
        int n1 = m - l + 1;
        int n2 = r - m;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++){
            L[i] = arr[i];
        }

        for (int i = m; i < n2; i++){
            R[i] = arr[i];
        }

        for (int i = 0; i < n1-1; i++){
            if (L[i] > L[i+1]){
                int temp = L[i];
                L[i] = L[i+1];
                L[i+1] = temp;
            }
        }

        for (int i = 0; i < n2-1; i++){
            if (R[i] > R[i+1]){
                int temp = R[i];
                R[i] = R[i+1];
                R[i+1] = temp;
            }
        }

        int j = 0;
        int k = 0;
        int[] res = new int[arr.length];
        int i = 0;

        while (j <= n1 && k <= n2){
            if (L[j] > R[k]){
                res[i] = R[k];
                res[i+1] = L[j];
            } else {
                res[i] = L[j];
                res[i+1] = R[k];
            }

            j++;
            k++;
            i = i + 2;
        }

        return res;
    }

    public static int[] sort(int[] arr, int l, int r){
        if (l < r){
            int m = l + (r-1)/2;

            sort(arr, l, m);
            sort(arr, m + 1, r);

            int[] res = merge(arr, l, m, r);
            return res;
        }

        return arr;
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

        System.out.println(Arrays.toString(L35A1.sort(arr, 0, n-1)));
    }
}