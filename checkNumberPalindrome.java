

public class checkNumberPalindrome {
    public static void main(String[] args) {
        int n = 12321;
        String s = String.valueOf(n);
        String sr = new StringBuilder(s).reverse().toString();
        System.out.println(n + (s.equals(sr)?" is a palindrome" : " is not a palindrome"));
    }
}
