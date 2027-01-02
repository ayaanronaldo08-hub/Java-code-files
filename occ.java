import java.util.Scanner;

public class occ {
    public static int occurences(String str, String pat){
        int increment = pat.length();
        int count = 0;

        for (int i = 0; i <= str.length()-increment; i++){
            if (str.substring(i,i+increment).equals(pat)){
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Enter pattern: ");
        String pat = sc.nextLine();

        System.out.println(pat + " occurs in " + str + " " + occ.occurences(str, pat) + " times");
    }
}
