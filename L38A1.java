import java.util.Scanner;

public class L38A1 {
    public static void frequency(String str){
        String checked = "";

        int count = 0;
        
        for (int i = 0; i < str.length(); i++){
            String e = str.substring(i,i+1);
            if (!(checked.contains(e))){
                checked = checked + e;
                for (int j = 0; j < str.length(); j++){
                if (str.substring(j,j+1).equals(e)){
                    count++;
                }
                }
                System.out.println(e + " appears " + count + " times");
                count = 0;
            } 
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        L38A1.frequency(str);
    }
}
