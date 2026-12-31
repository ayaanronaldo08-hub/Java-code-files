import java.util.Scanner;

public class L39A4 {
    public static String order(String str1, String str2){
    for (int i = 0; i < str1.length() && i < str2.length(); i++){
        if (str1.charAt(i) != str2.charAt(i)){
            if (str1.charAt(i) > str2.charAt(i)){
                return (str1 + " is lexicographically greater than " + str2);
            } else {
                return (str2 + " is lexicographically greater than " + str1);
            }
        }
    }

    if (str1.length() > str2.length()){
        return (str1 + " is lexicographically greater than " + str2);
    } else if (str2.length() > str1.length()){
        return (str2 + " is lexicographically greater than " + str1);
    }

    return (str1 + " is equal to " + str2);
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter str1:");
        String str1 = sc.nextLine();

        System.out.println("Enter str2:");
        String str2 = sc.nextLine();

        System.out.println(L39A4.order(str1,str2));
    }
}
