import java.util.*;

public class MainRemoveDuplicates {
    public static void main(String args[]) {
        int arr[] = {1, 1, 2, 2, 2, 3, 3};
        int k = removeDuplicates(arr);
        System.out.println("The array after removing duplicates is: ");
        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public static int removeDuplicates(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();   
        // Add only if not already present
        for (int i = 0; i < arr.length; i++) {
            if (!list.contains(arr[i])) {
                list.add(arr[i]);
            }
        }
        // Copy back to array
        int k = list.size();
        for (int i = 0; i < k; i++) {
            arr[i] = list.get(i);
        }
        return k;
    }
}