package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class Increasing_Decreasing {
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Enter the nth term first: "); 
        int n = scanner.nextInt(); 
        print(n); 
        scanner.close(); 
    }
    public static void print(int n)
    {
        if(n==0)
        {
            return; 
        }
        // if(n==1)
        // {
        //     System.out.print(n); 
        // }
        System.out.print(n + " "); 
        print(n-1); 
        System.out.print(n + " "); 
    }
}
