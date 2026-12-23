public class Binary_Search {
    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 7, 9, 11};
        int target = 7;

        int result = helper(nums, target);
        System.out.println(result); // 3
    }

    // Public helper that starts the recursion
    public static int helper(int[] nums, int target) {
        return helper(nums, target, 0, nums.length - 1);
    }

    // Actual recursive binary search
    private static int helper(int[] nums, int target, int lo, int hi) {
        if (lo > hi) {
            return -1; // not found
        }

        int mid = lo + (hi - lo) / 2;

        if (nums[mid] == target) { return mid; } 
        else if (nums[mid] > target) {
            return helper(nums, target, lo, mid - 1); // search left
        } 
        else 
        {
            return helper(nums, target, mid + 1, hi); // search right
        }
    }
}