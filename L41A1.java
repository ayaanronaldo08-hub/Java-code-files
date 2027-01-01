import java.util.Scanner;

public class L41A1 {
    public static boolean idenitfier(String str){
        String abc = "abcdefghijklmnopqrstuvwxyz";
        String ABC = abc.toUpperCase();
        String specials = "_";
        String nums = "1234567890";
        String allowed = abc + ABC + specials + nums;

        for (int i = 0; i < str.length(); i++){
            if (!(allowed.contains(str.substring(i,i+1)))){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Is " + str + " a valid java idenitfier: " + L41A1.idenitfier(str));

        sc.close();
    }
}
