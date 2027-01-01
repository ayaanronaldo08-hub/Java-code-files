import java.util.Scanner;
import java.util.ArrayList;

public class L41A3 {
    public static boolean unique(String str){
        String checked = "";

        for (int i = 0; i < str.length(); i++){
            if ((!checked.contains(str.substring(i,i+1)))){
                checked = checked + str.substring(i,i+1);
            } else {
                return false;
            }
        }

        return true;
    }

    public static String longestUnique(String str){
        ArrayList<String> uniques = new ArrayList<String>();

        for (int i = 0; i < str.length(); i++){
            for (int j = i + 1; j <= str.length(); j++){
                if (unique(str.substring(i,j))){
                    uniques.add(str.substring(i,j));
                }
            }
        }

        String longest = "";
        for (int i = 0; i < uniques.size(); i++){
            if (uniques.get(i).length() >= longest.length()){
                longest = uniques.get(i);
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("The longest unique string in " + str + " is " + L41A3.longestUnique(str));
    }
}
