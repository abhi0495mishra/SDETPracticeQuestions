
import java.util.Arrays;
public class StringsMethods {
    public static void main(String[] args) {
        String s = "AbcdefghijklmnopQrSTuVWZyZ";

        int sIndex = s.indexOf("f"); // Get the index of any character
        Character sChar = s.charAt(8); // Get the character of specifi index
        String sReplace = new StringBuilder(s).reverse().toString();
        String sLo = s.toLowerCase();
        String sUpp = s.toUpperCase();
        String sR = s.replaceAll("[a-z]", " ");
        String[] sArr = s.split("k");
        
        System.out.println(sIndex);
        System.out.println(sChar);
        System.out.println(sReplace);
        System.out.println(sLo);
        System.out.println(sUpp);
        System.out.println(sR);
        System.out.println(Arrays.toString(sArr));

    }
}
