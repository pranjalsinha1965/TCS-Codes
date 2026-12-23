package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class PowerLinear {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Enter the Base: "); 
        int a = scanner.nextInt(); 
        System.out.println("Enter the exponent: "); 
        int b = scanner.nextInt();
        System.out.println(a + " raised to the power " + b + " is " + powLog(a, b)); 
        scanner.close(); 
    }
    public static int pow(int a, int b)
    {
        if(b == 0) return 1;
        else return a * pow(a, b-1);
    }
    public static int powLog(int a, int b)
    {
        if(b == 0) return 1; 
        int call = powLog(a, b/2); 
        if(b%2 == 0) return call*call; 
        else return a*call*call; 
    }
}

// if(b==0) ? 1 : return pow(a, b-1); 