import java.util.Scanner;

public class L39A1 {
    public static boolean substring(String str1, String str2){
        if (str1.contains(str2)){
            return true;
        }

        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string 1: ");
        String str1 = sc.nextLine();

        System.out.println("Enter string 2: ");
        String str2 = sc.nextLine();

        System.out.println("Is \"" + str2 + "\" a substring of \"" + str1 + "\": " + L39A1.substring(str1, str2));
    }
}
