package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class raisedToPower {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt(); 
        int x = scanner.nextInt(); 
        int result = power(n, x); 
        System.out.println(result); 
        scanner.close(); 
    }
    public static int power(int a, int b)
    {
        if(b == 0) return 1;
        return a * power(a, b-1); 
    }
}
