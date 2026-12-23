public class findNonRepeatingElements {
    static void findNonRepeatingElement(int nums[]) 
    {
        boolean chk;
        for (int i = 0; i < nums.length; i++) 
        {
            chk = false;
            for (int j = 0; j < nums.length; j++) 
            {
                if (i != j && nums[i] == nums[j]) 
                {
                    chk = true;
                    break;
                }
            }
            if (!chk) System.out.print(nums[i] + " ");
        }
    }  
    public static void main(String[] args) {
        int nums[] = {1, 2, -1, 1, 3, 1};
        System.out.println("Non-repeating numbers are: ");
        findNonRepeatingElement(nums);
    }
}

// The above one is Brute force approach 
// In the coming codes we will see how code is optimized using hashmaps 

// import java.util.*;
// public class Main {
//     public void findNonRepeatingElement(int[] nums)
//     {
//         Map<Integer, Integer> hashMap = new HashMap<>();
//         for(int num: nums)
//         {
//             hashMap.put(nums, hashMap.getOrDefault(nums, 0) + );
//         }
//         System.out.println("Non - repeating numbers are: ");
//         for(Map.Entry<Integer, Integer> entry : hashMap.entrySet())
//         {
//             if(entry.getValue() == 1)
//             {
//                 System.out.println(entry.getKey() + " ");
//             }
//         }
//     }
// }

// public class Main{
//     public static void main(String args[])
//     {
//         Main sol = new Main();
//         int[] nums = {1, 2, -1, 1, 3, 1};
//         sol.findNorepeatingElement(nums);
//     }
// }