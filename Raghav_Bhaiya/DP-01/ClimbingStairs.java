// import java.util.Arrays; 
public class ClimbingStairs {
    // public static void main(String args[])
    // {
    //     int cost[] = {10, 15, 20};
    //     int minCost = minCostClimbingStairs(cost);
    //     System.out.println("Minimum cost to reach the top: " + minCost);

    //     int n = 5; // Number of steps
    //     int ways = climbStairs(n);
    //     System.out.println("Number of distinct ways to climb to the top: " + ways);
    // }
    // static int minCostClimbingStairs(int[] cost) {
    //     int n = cost.length;
    //     int[] dp = new int[n + 1]; // dp[i] represents the minimum cost to reach step i
    //     dp[0] = 0; // Starting point, no cost
    //     dp[1] = 0; // Starting point, no cost

    //     for (int i = 2; i <= n; i++) {
    //         dp[i] = Math.min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2]);
    //     }

    //     return dp[n]; // Minimum cost to reach the top
    // }
    // public static int climbStairs(int n)
    // {
    //     if(n == 1) return 1;
    //     if(n == 2) return 2;
    //     int prev2 = 1, prev1 = 2, curr = 0;
    //     for(int i = 3; i <= n; i++)
    //     {
    //         curr = prev1 + prev2;
    //         prev2 = prev1;
    //         prev1 = curr;
    //     }
    //     return curr;
    // }    
    // how to do a dp based approach ?
    // Create a dp array where dp[i] represents the number of ways to reach the ith step
    public static int climbStairs(int[] cost)
    {
        int n = cost.length; 
        int[] dp = new int[n]; 
        dp[0] = cost[0]; 
        dp[1] = cost[1]; 
        for(int i=2; i<n; i++)
        {
            dp[i] = cost[i] + Math.min(dp[i-1], dp[i-2]); 
        }
        return Math.min(dp[n-2], dp[n-1]); 
    }
}

// class Solution{
//     static int[] dp; 
//     static int minCostClimbingStairs(int[] cost)
//     {
//         int n = cost.length; 
//         dp = new int[n]; 
//         Arrays.fill(dp, -1); 
//         return Math.min(minCost(0, cost), minCost(1, cost)); 
//     }
//     private static int minCost(int i, int[] cost)
//     {
//         if(i >= cost.length) return 0; 
//         if(dp[i] != -1) return dp[i]; 
//         return dp[i] = cost[i] + Math.min(minCost(i+1, cost), minCost(i+2, cost)); 
//     }
// }