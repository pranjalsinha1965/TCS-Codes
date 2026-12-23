package Raghav_Bhaiya.Arrays;

public class RotatedSearch {
    public static int search(int[] nums, int target)
    {
        int low = 0; 
        int high = nums.length - 1; 
        while(low <= high)
        {
            int mid = low + (high - low) / 2; 
            if(nums[mid] == target)
            {
                return mid; 
            }
            else if(nums[low] <= nums[mid])
            {
                if(target >= nums[low] && target < nums[mid])
                {
                    high = mid - 1; 
                }
                else 
                {
                    low = mid + 1; 
                }
            }
            else 
            {
                if(target > nums[mid] && target <= nums[high])
                {
                    low = mid + 1; 
                }
                else 
                {
                    high = mid - 1; 
                }
            }
        }
        return -1; 
    }
    public static void main(String[] args)
    {
        int[] numsTestCaseOne = {4, 5, 6, 7, 0, 1, 2}; 
        int targetOne = 0;
        System.out.println("Test Case - 1: ");
        System.out.println(search(numsTestCaseOne, targetOne)); 

        int[] numsTestCaseTwo = {4, 5, 6, 7, 0, 1, 2}; 
        int targetTwo = 3;
        System.out.println("Test Case - 2"); 
        System.out.println(search(numsTestCaseTwo, targetTwo)); 

        int[] numsTestCaseThree = {1}; 
        int targetThree = 0; 
        System.out.println("Test Case - 3: "); 
        System.out.println(search(numsTestCaseThree, targetThree)); 
    }
}
