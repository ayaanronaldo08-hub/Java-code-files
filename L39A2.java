import java.util.Scanner;

public class L39A2 {
    public static int frequency(String str, String c){
        int count = 0;

        for (int i = 0; i < str.length(); i++){
            if (str.substring(i,i+1).equals(c)){
                count++;
            }
        }

        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Enter substring: ");
        String c = sc.nextLine();

        System.out.println("\"" + c + "\" appears " + L39A2.frequency(str, c) + " times in \"" + str + "\"");
    }
}
