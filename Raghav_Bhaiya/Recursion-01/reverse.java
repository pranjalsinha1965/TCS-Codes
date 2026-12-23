package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class reverse {
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Please enter the first number: ");
        int n = scanner.nextInt();  
        int result = reversedDigits(n); 
        System.out.println("Reversed number is: " + result); 
        scanner.close(); 
    }
    public static int reversedDigits(int n)
    {
        int ans = 0;
        while(n > 0)
        {
            ans = ans * 10;
            ans += n % 10;  
            n /= 10; 
        }
        return ans; 
        // if(n == 0)
        // {
        //     return; System.out.println(n); 
        // }
        // reverse(n/10, ans*10 + n%10); 
    }
}
