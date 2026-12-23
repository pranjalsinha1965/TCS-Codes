package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class GCD_Numbers {
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number: "); 
        int n = scanner.nextInt(); 
        System.out.println("Enter the second number: "); 
        int m = scanner.nextInt(); 
        int result = gcd(n, m); 
        System.out.println(result); 
        scanner.close(); 
    }
    public static int gcd(int a, int b)
    {
        if(b == 0)
        {
            return a; 
        }
        return gcd(b, a%b); 
    }
}
