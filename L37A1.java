import java.util.Scanner;

public class L37A1{
    public static boolean palindrome(String str){
        String og = str;
        String rev = "";
        for (int i = str.length()-1; i >= 0; i--){
            rev = rev + og.charAt(i);
        }

        if (og.equals(rev)){
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Is " + str + " a palindrome: " + L37A1.palindrome(str));

        sc.close();
    }
}