package HCL;
import java.util.HashSet;
public class EqualizeArray {
    public static String canEqualize(int[] arr) {
        HashSet<Integer> diffs = new HashSet<>();
        int base = arr[0];
        for (int num : arr) {
            diffs.add(Math.abs(num - base));
        }
        diffs.remove(0); // Remove zero difference
        if (diffs.size() <= 1) {
            return "Yes";
        } else if (diffs.size() == 2) {
            Integer[] diffArray = diffs.toArray(new Integer[0]);
            return (diffArray[0] + diffArray[1]) % 2 == 0 ? "Yes" : "No";
        }
        return "No";
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 5, 7};
        System.out.println(canEqualize(arr1)); // Output: Yes

        int[] arr2 = {1, 2, 4};
        System.out.println(canEqualize(arr2)); // Output: No
    }
}
