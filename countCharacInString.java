
import java.util.Map;
import java.util.HashMap;
public class countCharacInString {

    public static void main(String[] args) {
        
        String s = "I am preparing for my next interview";

        String cleanTxt = s.replaceAll("[^a-zA-Z]", " ");

        Map<Character, Integer> map = new HashMap<>();

        for(char c: cleanTxt.toCharArray())
        {
            if(c != ' '){

                map.put(c, map.getOrDefault(c,0) + 1);

            }
        }

        System.out.println(map);
    }
    
}
