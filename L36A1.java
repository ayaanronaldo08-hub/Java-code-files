import java.util.Scanner;

public class L36A1{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("Enter number of characters: ");
       int n = sc.nextInt();
       sc.nextLine();

       char[] ch = new char[n];

       System.out.println("Enter:");

       ch = sc.next().toCharArray();
        
       String original = "";

       System.out.println("Printing original:");
       for (int i = 0; i < n; i++){
        original = original + ch[i];
       }

       System.out.println(original);

       System.out.println();

       String reverse = "";

       System.out.println("Printing reverse:");
       for (int i = ch.length-1; i >= 0; i--){
        reverse = reverse + ch[i];
       }

       System.out.println(reverse);

       sc.close();

       System.out.println("Combined: " + original + reverse);
    }
}