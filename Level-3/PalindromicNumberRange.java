public class PalindromicNumberRange {
    static boolean isPalindrome(int n)
    {
         
        int reverse = 0;
        int temp = n;
        while(temp>0) {
            reverse = reverse*10 + temp%10;
            temp = temp/10;
        }
       if(n==reverse)return true;
       return false;
    }
    public static void main(String args[])
    {
        int min = 100;
        int max = 150;
        for(int i=min; i<=max; i++) {
            if(isPalindrome(i)) {
                System.out.print(i + " ");
            }
        }
    }
}    


// class Solution{
//     public boolean isPalindrome(int n)
//     {
//         long num = Math.abs((long) n);
//         long reverse = 0;
//         long temp = num;
//         while (temp > 0)
//         {
//             long digit = temp % 10;
//             reverse = reverse * 10 + digit; 
//             temp = temp / 10; 
//         }
//         return num == reverse; 
//     }
// }
