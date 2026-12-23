public class minimumCostPath {
    public static int minCostPath(int[][] cost, int m, int n) {
        int[][] dp = new int[m][n];
        dp[0][0] = cost[0][0];
        // Initialize first column of total cost(dp) array
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i - 1][0] + cost[i][0];
        }
        // Initialize first row of total cost(dp) array
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j - 1] + cost[0][j];
        }
        // Construct the rest of the dp array
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1])) + cost[i][j];
            }
        }
        return dp[m - 1][n - 1];
    }
}

// Given a square matrix grid[][], each cell of which contains an integer cost that represents a cost to traverse through that cell, we need to find a path from the top left cell to the bottom right cell by which the total cost incurred is minimum.  From the cell (i,j) we can go (i,j-1), (i, j+1), (i-1, j), (i+1, j).  

// public class minimumCostPath {
//     public static int minCostPath(int[][] cost, int m, int n) {
//         int[][] dp = new int[m][n];
//         dp[0][0] = cost[0][0];
//         // Initialize first column of total cost(dp) array
//         for (int i = 1; i < m; i++) {
//             dp[i][0] = dp[i - 1][0] + cost[i][0];
//         }
//         // Initialize first row of total cost(dp) array
//         for (int j = 1; j < n; j++) {
//             dp[0][j] = dp[0][j - 1] + cost[0][j];
//         }
//         // Construct the rest of the dp array
//         for (int i = 1; i < m; i++) {
//             for (int j = 1; j < n; j++) {
//                 dp[i][j] = Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1])) + cost[i][j];
//             }
//         }
//         return dp[m - 1][n - 1];
//     }
// }