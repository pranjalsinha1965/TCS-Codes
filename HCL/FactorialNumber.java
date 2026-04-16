package HCL;

public class FactorialNumber {
    public static int factorial(int num)
    {
        int ans = 1;
        for(int i=2; i<=num; i++)
        {
            ans*=i;
        }
        return ans;
    }
    public static void main(String[] args)
    {
        int num = 5;
        System.out.println(factorial(num));
    }
}
