public class friendsPairingProblem {
    public static void main(String[] args) {
        int n = 4;
        System.out.println("Number of ways to pair " + n + " friends: " + countWays(n));
    }

    public static int countWays(int n) {
        if (n <= 2) {
            return n;
        }
        return countWays(n - 1) + (n - 1) * countWays(n - 2);
    }
}

// if(n <= 2) return n; 
// return countFriends(n-1) + (n-1)*countFriends(n-2);

// public class FriendsPairingProblem{
//     public long countFriendsPairings(int n)
//     {
//         long[] dp = new long[n+1]; 
//         return friends(n, dp); 
//     }
//     public long friends(int n, long[] dp)
//     {
//         if(n <= 2) return n; 
//         if(dp[n] != 0) return dp[n]; 
//         return dp[n] = friends(n-1, dp) + (n-1)*friends(n-2, dp); 
//     }
// }