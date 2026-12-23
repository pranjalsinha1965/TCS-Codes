package Raghav_Bhaiya.Arrays;

public class maxSubArraySumCircular {
    public static int maxSubarraySumCircular(int[] arr)
    {
        int totalSum = 0; 
        int currMaxSum = 0; 
        int currMinSum = 0; 
        int maxSum = arr[0]; 
        int minSum = arr[0]; 
        for(int i=0; i<arr.length; i++)
        {
            currMaxSum = Math.max(currMaxSum + arr[i], arr[i]); 
            maxSum = Math.max(maxSum, currMaxSum); 
            currMinSum = Math.min(currMaxSum + arr[i], arr[i]); 
            minSum = Math.min(minSum, currMinSum); 
            totalSum += arr[i]; 
        }
        int normalSum = maxSum; 
        int circularSum = totalSum - minSum; 
        if(minSum == totalSum)
        {
            return normalSum;  
        }
        return Math.max(normalSum, circularSum); 
    }
    public static void main(String args[])
    {
        int[] numsOne = {1, -2, 3, 2}; 
        int[] numsTwo = {5, -3, 5}; 
        System.out.println("Test Case - 1: "); 
        System.out.println(maxSubarraySumCircular(numsOne)); 
        System.out.println("Test Case - 2: "); 
        System.out.println(maxSubarraySumCircular(numsTwo)); 
    }
}
