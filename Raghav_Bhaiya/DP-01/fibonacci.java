public class fibonacci{
    public static int fibonacci(int n)
    {
            int[] dp = new int[n+1];
            if(n >= 1)
            {
                dp[1] = 1;
            } 
            for(int i=2; i<=n; i++)
            {
                dp[i] = dp[i-1] + dp[i-2];
            
            } 
            return dp[n]; 
    }
    // public int fibo(int n)
    // {
    //     if(n <= 1) return n; 
    //     int ans = fibo(n-1) + fibo(n-2); 
    //     if(dp[n] != 0) return dp[n]; 
    //     dp[n] = ans; 
    //     return ans; 
    // }
    // public int nthFibonacci(int n)
    // {
    //     // idx from 0 to n
    //     dp = new int[n+1]; 
    //     return fibo(n); 
    // }
}