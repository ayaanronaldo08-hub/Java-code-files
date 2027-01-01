import java.util.Scanner;
import java.util.ArrayList;

public class L41A2 {
    public static boolean palindrome(String str){
        String rev = "";
        char[] og = str.toCharArray();

        for (int i = str.length()-1; i >= 0; i--){
            rev = rev + og[i];
        }

        if (str.equals(rev)){
            return true;
        }

        return false;
    }

    public static String longestPalindrome(String str){
        ArrayList<String> palindromes = new ArrayList<String>();

        for (int i = 0; i < str.length(); i++){
            for (int j = i + 1; j <= str.length(); j++){
                if (palindrome(str.substring(i,j))){
                    palindromes.add(str.substring(i,j));
                }
            }
        }

        String longest = "";
        for (int i = 0; i < palindromes.size(); i++){
            if (palindromes.get(i).length() > longest.length()){
                longest = palindromes.get(i);
            }
        }

        return longest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Longest palindrome in " + str + " is " + L41A2.longestPalindrome(str));
    }
}
