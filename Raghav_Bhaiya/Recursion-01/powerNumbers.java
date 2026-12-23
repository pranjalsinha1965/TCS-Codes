package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class powerNumbers {
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in); 
        int n = scanner.nextInt(); 
        int result = reverseExponentiation(n); 
        System.out.println(result); 
        scanner.close(); 
    }
    public static int pow(int a, int b)
    {
        if(b == 0) return 1; 
        int call = pow(a, b/2); 
        if(b%2 == 0) return call*call; 
        else return call*call*b; 
    }
    public static int reverseExponentiation(int n)
    {
        if(n == 10) return 10; 
        return pow(n, n); 
    }
}
