package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class OneToN {
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in); 
        int n = scanner.nextInt(); 
        print(1, n); 
        scanner.close(); 
    }
    public static void print( int x, int n)
    {
        if(x > n) return; 
        System.out.println(x); 
        print(x+1, n); 
    }
}
