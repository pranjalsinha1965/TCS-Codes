package Advanced;

public class PalindromeCheck {
    // Function to check if a string is a palindrome
    static int isPalindrome(String s) {
        // If reverse string is equal to given string, then it is palindrome.
        return s.equals(new StringBuilder(s).reverse().toString()) ? 1 : 0;
    }
    public static void main(String[] args) {
        String s = "abba";
        System.out.println(isPalindrome(s)); // Output: 1
    }
}

