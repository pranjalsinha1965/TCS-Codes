package Advanced;

public class Factorial {
    public static int factorial(int n)
    {
        int ans = 1;
        for(int i=2; i<n; i++)
        {
            ans *= i;
        }
        return ans;
    }
    public static int fact(int n)
    {
        if(n == 0 || n == 1)
        return 1;
        return n * fact(n - 1);
    }
    public static void main(String args[])
    {
        int num = 5;
        int resultUsingLoop = factorial(num);
        int resultUsingRecursion = fact(num);
        System.out.println("Factorial using loops is: ");
        System.out.println("The factorial of: " + num + " is: " + resultUsingLoop);
        System.out.println("Factorial using recursive approach");
        System.out.println("Tge factorial of: " + num + " is: " + resultUsingRecursion);
    }
}
