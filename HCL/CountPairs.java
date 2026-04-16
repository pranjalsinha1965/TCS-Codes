package HCL;
import java.util.HashMap;
public class CountPairs {
    public static int countPairs(int[] arr, int targetSum) {
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        int count = 0;
        for (int num : arr) {
            int complement = targetSum - num;
            if (freqMap.containsKey(complement)) {
                count += freqMap.get(complement);
            }
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 7, -1, 5};
        int targetSum = 6;
        System.out.println(countPairs(arr, targetSum)); // Output: 3
    }
}
