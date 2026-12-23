package Raghav_Bhaiya.Arrays;

public class ProductExceptItself {
    public static void main(String args[])
    {
        int[] numsOne = {1, 2, 3, 4};
        int[] numsTwo = {-1, 1, 0, -3, 3}; 
        System.out.println("Test Case - 1");
        System.out.println(productExceptSelf(numsOne)); 
        System.out.println(productExceptSelf(numsTwo)); 
    }
    public static int[] productExceptSelf(int[] nums)
    {
        int n = nums.length; 
        int[] prefix = new int[n]; 
        int[] suffix = new int[n]; 
        int[] res = new int[n]; 
        prefix[0] = 1; 
        for(int i=1; i<n; i++)
        {
            prefix[i] = prefix[i-1] * nums[i-1]; 
        }
        suffix[n-1] = 1; 
        for(int i=n-2; i>=0; i--)
        {
            suffix[i] = suffix[i+1] * nums[i+1]; 
        }
        for(int i=0; i<n; i++)
        {
            res[i] = suffix[i] * prefix[i]; 
        }
        return res; 
    }
}
