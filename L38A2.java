import java.util.Scanner;
import java.util.Arrays;

public class L38A2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();

        CharOccur[] elements = L38A2.frequency(str);
        int size = elements.length;

        for (int i = 0; i < size; i++){
            if (elements[i] != null){
                System.out.println(elements[i].getC() + " appears " + elements[i].getOcc() + " times");
            }
        }
    }

    public static CharOccur[] frequency(String str){
        String checked = "";

        CharOccur[] elements = new CharOccur[str.length()];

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
                CharOccur element = new CharOccur(e, count);
                elements[i] = element;
                count = 0;
            } 
        }

        return elements;
    }
}

class CharOccur{
    private int occ = 0;
    private String c;

    public CharOccur(String c, int occ){
        this.c = c;
        this.occ = occ;
    }

    public String getC(){
        return this.c;
    }

    public int getOcc(){
        return this.occ;
    }
}
