package Advanced;

class PalindromeCheck {
    public boolean isPalindrome(int n)
    {
        if (n < 0)
        {
            return false;
        }
        long originalNum = n;
        long reversedNum = 0;
        long temp = n;

        while(temp != 0) {
            long digit = temp % 10;
            reversedNum = reversedNum * 10 + digit;
            temp /= 10;
        }

        return originalNum == reversedNum;
    }
}


public class NumberPalindrome{
    public static void main(String[] args)
    {
        PalindromeCheck sol = new PalindromeCheck();
        int num1 = 121;
        int num2 = -121;
        int num3 = 12345;

        System.out.println(num1 + " is a palindrome? " + sol.isPalindrome(num1));
        System.out.println(num2 + " is a palindrome? " + sol.isPalindrome(num2));
        System.out.println(num3 + " is a palindrome? " + sol.isPalindrome(num3));
    }
}