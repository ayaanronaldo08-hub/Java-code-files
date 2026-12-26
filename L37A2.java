import java.util.Scanner;

public class L37A2 {
    public static boolean anagrams(String str1, String str2){
        if (str1.length() != str2.length()){
            return false;
        } else {
            for (int i = 0; i < str1.length(); i++){
                if (!(str1.contains(str2.substring(i,i+1)))){
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str1 = sc.nextLine();

        System.out.println("Enter next string: ");
        String str2 = sc.nextLine();

        System.out.println("Are " + str1 + " and " + str2 + " anagrams: " + L37A2.anagrams(str1,str2));

        sc.close();
    }
}
