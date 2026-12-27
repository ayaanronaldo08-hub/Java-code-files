import java.util.Scanner;

public class Pangram {

    public static boolean pangram(String str){
        String alphabet = "abcdefghijklmnopqrstuv";

        for (int i = 0; i < alphabet.length(); i++){
            if (!(str.contains(alphabet.substring(i,i+1)))){
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Is \"" + str + "\" a pangram: " + Pangram.pangram(str));

        sc.close();
    }
}
