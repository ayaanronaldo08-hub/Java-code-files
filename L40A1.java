import java.util.Scanner;
import java.util.Arrays;

public class L40A1 {
    public static void KMP(String str){
        int i = 0;
        int len = 0;
        int[] lps = new int[str.length()];
        char[] ch = new char[str.length()];

        while (i < str.length()-1){
            if (i == 0){
                lps[0] = 0;
                i++;
            }

            if (len == 0 && ch[i] != ch[len]){
                lps[i] = 0;
            }

            if (ch[i] == ch[len]){
                lps[i] = len;
                i++;
                len++; 
            }

            if (ch[i] != ch[len]){
                len = lps[len-1];
            }
        }

        System.out.print(Arrays.toString(lps));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        L40A1.KMP(str);
    }
}
