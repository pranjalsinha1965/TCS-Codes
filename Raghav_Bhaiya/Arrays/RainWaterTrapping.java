package Raghav_Bhaiya.Arrays;

public class RainWaterTrapping {
    public static void main(String args[])
    {
        int[] height1 = {0,1,0,2,1,0,1,3,2,1,2,1}; 
        int[] height2 = {4,2,0,3,2,5}; 
        System.out.println("Test Case - 1: ");
        System.out.println(sol(height1)); 
        System.out.println("Test Case - 2"); 
        System.out.println(sol(height2)); 
    }
    public static int sol(int[] arr)
    {
        int ans = 0; 
        int n = arr.length; 
        int[] left = new int[n]; 
        int[] right = new int[n]; 
        left[0] = arr[0]; 
        for(int i=1; i<n; i++)
        {
            left[i] = Math.max(left[i-1], arr[i]); 
        }
        right[n-1] = arr[n-1]; 
        for(int i=n-2; i>=0; i--)
        {
            right[i] = Math.max(right[i+1], arr[i]); 
        }
        for(int i=0; i<n; i++)
        {
            int temp = Math.min(left[i], right[i]); 
            ans += temp - arr[i]; 
        }
        return ans; 
    }
}
