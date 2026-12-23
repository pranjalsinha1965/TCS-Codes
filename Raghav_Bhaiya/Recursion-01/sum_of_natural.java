package Raghav_Bhaiya.Recursion;
import java.util.Scanner; 
public class sum_of_natural {
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in); 
        int n = scanner.nextInt(); 
        int result = findSum(n); 
        System.out.println(result); 
        scanner.close(); 
    }
    public static int findSum(int x)
    {
        if(x==1) return 1; 
        return x + findSum(x-1); 
    }
}
