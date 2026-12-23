package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class NthFibonacci {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Please enter nth term of fibonacci series: "); 
        int n = scanner.nextInt(); 
        int nthTerm = fibonacci(n); 
        System.out.println("nth term of fibonacci series at: " + n + " is: " + nthTerm); 
        scanner.close(); 
    }
    public static int fibonacci(int n)
    {
        if(n <= 1) return n; 
        int f[] = new int[n+1]; 
        f[0] = 0;
        f[1] = 1; 
        for(int i=2; i<=n; i++)
        {
            f[i] = f[i-1] + f[i-2]; 
        }
        return f[n]; 
    }
}
