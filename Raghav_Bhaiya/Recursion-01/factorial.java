package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class factorial {
    public static void main(String[] args)
    {
        Scanner scanner  = new Scanner(System.in); 
        int n = scanner.nextInt(); 
        int result = NthTermfactorial(n); 
        System.out.println(result); 
        scanner.close(); 

    }   
    public static int NthTermfactorial(int n)
    {
        if(n == 0 || n == 1)
        {
            return 1;  
        }
        return n * NthTermfactorial(n-1); 
    }
}

// ternary operator:
// if(n<=1)  ? return 1 : return n * factorial(n-1); 