import java.util.Scanner;

public class LongestPalindromeSubstring {

    public static String longSubSPalindrome(String s) {

        String longest = "";
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {

                String sub = s.substring(i, j);
                String rev = new StringBuilder(sub).reverse().toString();

                if (sub.equals(rev) && sub.length() > longest.length()) {
                    longest = sub;
                }

            }
        }

        return longest;
    }

    public static void main(String[] args) {

        try (Scanner scan = new Scanner(System.in)) {
            String s = scan.nextLine();

            System.out.println("The longest substring palindrome is " + LongestPalindromeSubstring.longSubSPalindrome(s));
        }

    }
}
