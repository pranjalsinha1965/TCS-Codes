package Advanced;

import java.math.BigInteger;

public class FindGCD {
    static int gcd(int a, int b)
    {
        return (b == 0) ? a : gcd(b, a % b);
    }

    //Driver Code 
    public static void main(String[] args)
    {
        int a = 20, b = 28;
        System.out.println(gcd(a, b));
        // Convert to BigInteger and compute GCD
        int gcd = BigInteger.valueOf(a).gcd(BigInteger.valueOf(b)).intValue();
        System.out.println("GCD Calculation using BigINT: ");
        System.out.println(gcd);
    }
}
