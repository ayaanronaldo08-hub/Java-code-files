import java.util.Scanner;
import java.util.ArrayList;

public class Substring {
    public static ArrayList<String> substring(String str, int n){
        ArrayList<String> substrings = new ArrayList<String>();

        for (int i = 0; i <= str.length()-n; i++){
            if (!(substrings.contains(str.substring(i,i+n)))){
                substrings.add(str.substring(i,i+n));
            }
        }

        return substrings;
    }

    public static void occ(String str, int n){
        ArrayList<String> substrings = substring(str,n);

        int count = 0;
        for (int i = 0; i < substrings.size(); i++){
            String substring = substrings.get(i);
            for (int j = 0; j <= str.length()-n; j++){
                if (str.substring(j,j+n).equals(substring)){
                    count++;
                }
            }
            System.out.println(substring + " shows up " + count + " times");
            count = 0;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Enter length:");
        int n = sc.nextInt();

        Substring.occ(str, n);
    }
}
