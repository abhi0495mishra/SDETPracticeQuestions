import java.util.Map;
import java.util.HashMap;

public class longestSubstringWOrepeat {
    
    public static void main(String[] args)
    {
        // longest subsstring
        String s = "abcabcabdeftg";

        // Approach - Sliding Window concept

        Map<Character, Integer> map = new HashMap<>();   // this is like a WINDOW

        int left = 0;
        int start = 0;
        int maxLen = 0;

        for(int right = 0 ; right<s.length();right++)
        {
            char c = s.charAt(right);

            // if the character already exists in WINDOW, then move left pointer

            if(map.containsKey(c)){
                left = Math.max(left,map.get(c) + 1);
            }

            map.put(c,right); // update the last seen index

            if(right-left + 1>maxLen){
                maxLen = right - left + 1;
                start = left;
            }

        }

        System.out.println(s.substring(start, start+maxLen));


    }
}
