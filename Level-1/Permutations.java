public class Permutations {
    static int fact(int n)
    {
        int ans = 1;
        for(int i=1; i<=n; i++)
        {
            ans *= i;
        }
        return ans;
    }
    public static void main(String args[])
    {
        int n = 6, r = 4;
        int num = fact(n);
        int den = fact(n - r);
        System.out.println(num / den);
    }
}

// import java.util.*;
// class Solution {
//     private void backtrack(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> result)
//     {
//         if(current.size() == nums.length)
//         {
//             result.add(new ArrayList<>(current));
//             return;
//         }
//         for(int i=0; i<nums.length; i++)
//         {
//             if(used[i]) continue;
//             used[i] = true;
//             current.add(nums[i]);
//             backtrack(nums, used, current, result);
//             current.remove(current.size() - 1);
//             used[i] = false;
//         }
//     }
//     public List<List<Integer>> permute(int[] nums)
//     {
//         List<List<Integer>> result = new ArrayList<>();
//         List<Integer> current = new ArrayList<>();
//         boolean[] used = new boolean(nums.length);
//         backtrack(nums, used, current, result);
//         return result;
//     }
// }


// public class Main{
//     public static void main(String args[])
//     {
//         int[] nums = {1, 2, 3};
//         Solution sol = new Solution();
//         List<List<Integer>> permutations = sol.permutations;
//         for(Lst<Integer> per: prermutations)
//         {
//             for(int num: perm)
//             {
//                 System.out.println(num + " ");
//             }
//             System.out.println();
//         }
//     }
// }
