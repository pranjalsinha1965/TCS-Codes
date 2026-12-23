package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class NToOne {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in); 
        int n = scanner.nextInt(); 
        print(n-1); 
        scanner.close(); 
    }
    public static void print(int n)
    {
        if(n == 0) return; 
        System.out.println(n); 
        print(n-1); 
    }
}
