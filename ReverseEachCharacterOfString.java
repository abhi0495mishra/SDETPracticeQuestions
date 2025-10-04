
public class ReverseEachCharacterOfString {

    public static void main(String[] args){


        String s = "I should have done this question in interview";

        String[] sArr = s.split(" ");

        StringBuilder sB = new StringBuilder();

        for(String st : sArr)
        {
            sB.append(new StringBuilder(st).reverse().toString());
            sB.append(" ");
        }

        System.out.println(sB.toString().trim());
    }
    
}
