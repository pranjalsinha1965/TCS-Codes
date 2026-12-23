package Important;

public class MissingNumber {
    public static int missingNumber(int[] nums)
    {
        int n = nums.length; 
        int result = n; 
        for(int i=0; i<n; i++)
        {
            result ^= i ^ nums[i];
        }
        return result; 
    }
}
