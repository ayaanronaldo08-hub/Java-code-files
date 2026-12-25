import java.util.Scanner;

public class STRINGCALL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of characters:");
        int n = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter word: ");
        char[] ch = new char[n];

        ch = sc.nextLine().toCharArray();

        String og = "";
        for (int i = 0; i < n; i++){
            og = og + ch[i];
        }

        System.out.println("Original: " + og + ". " + "Length: " + og.length());

        String first = "";
        String second = "";
        
        if (og.length() % 2 != 0){
            first = og.substring(0,og.length()/2);
            second = og.substring(og.length()/2 + 1);
        } else {
            first = og.substring(0,og.length()/2);
            second = og.substring(og.length()/2);
        }

        System.out.println("First half: " + first);
        System.out.println("Second half: " + second);
        
    }
}
