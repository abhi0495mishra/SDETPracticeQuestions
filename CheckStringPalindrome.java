
public class CheckStringPalindrome {
    
    public static void main(String[] args) {
        
        String s = "aba";

        String sL = s.toLowerCase();
        
        String slR = new StringBuilder(sL).reverse().toString();
        if(sL.equals(slR)){
            System.out.println(s + " is a palindrome");
        }
        else{
            System.out.println(s + " is not a palindrome");
        }
    }
}
