import java.util.Scanner;

public class L39A3 {
    public static String replace(String str, String sub, String rep){
        String res = "";

        if (str.indexOf(sub) >= str.length()/2-1){
            res = str.substring(0,str.indexOf(sub));
            res.trim();
            rep.trim();
            res = res + " " + rep;
        } else {
            res = str.substring(str.indexOf(sub) + sub.length() + 1);
            res.trim();
            rep.trim();
            res = rep + " " + res;
        }

        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Enter string to replace: ");
        String sub = sc.nextLine();

        System.out.println("Enter string to add: ");
        String rep = sc.nextLine();

        System.out.println("Result: " + L39A3.replace(str, sub, rep));
    }
}
