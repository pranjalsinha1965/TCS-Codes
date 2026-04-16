package HCL;

public class PalindromeString{
    public static String isPalindrome(String str)
    {
        String cleanedStr = str.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = cleanedStr.length() - 1;
        while (left < right) {
            if (cleanedStr.charAt(left) != cleanedStr.charAt(right)) {
                return "Not Palindrome";
            }
            left++;
            right--;
        }
        return "Palindrome";
    }
    public static void main(String[] args)
    {
        String sentence = "Level";
        System.out.println(isPalindrome(sentence));
    }
}