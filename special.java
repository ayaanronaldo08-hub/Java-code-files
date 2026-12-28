import java.util.Scanner;

public class special{
    public static void count(String str){
        String checked = "";
        String targets = "0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

        int count = 0;
        for (int i = 0; i < str.length(); i++){
            if (targets.contains(str.substring(i,i+1))){
                if (!(checked.contains(str.substring(i,i+1)))){
                    for (int j = 0; j < str.length(); j++){
                        if (str.substring(i,i+1).equals(str.substring(j,j+1))){
                            count++;
                        }
                    }
                    System.out.println(str.substring(i,i+1) + " appears " + count + " times");
                }
            }
            count = 0;
        }
    }

    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter email: ");
        String str = sc.nextLine();

        System.out.println("Frequency of special and numerical characters in " + str + ":");
        special.count(str);
    }
}