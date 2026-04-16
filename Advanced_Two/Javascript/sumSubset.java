package Advanced_Two.Javascript;
// import java.util.Arrays;

public class sumSubset {
    public static boolean isSubsetSum(int[] arr, int sum)
    {
        int n = arr.length;
        boolean[] prev = new boolean[sum + 1];
        boolean[] curr = new boolean[sum + 1];
        prev[0] = true;
        for(int i=1; i<=n; i++)
        {
            for(int j = 0; j<=sum; j++)
            {
                if (j < arr[i - 1])
                {
                    curr[j] = prev[j];
                }
                else 
                {
                    curr[j] = prev[j] || prev[j - arr[i - 1]];
                }
            }
            System.arraycopy(curr, 0, prev, 0, sum);

        }
        return prev[sum];
    }
    public static void main(String[] args)
    {
        int[] arr = {3, 34, 12, 5, 2};
        int sum = 9;
        if (isSubsetSum(arr, sum))
        {
            System.out.println("true");
        } else {
            System.out.println("False");
        }
    }
}
