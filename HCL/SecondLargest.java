package HCL;
public class SecondLargest {
    public static int secondLargest(int[] arr) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        if (second == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Array must contain at least two distinct elements.");
        }
        return second;
    }
    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 1, 3};
        System.out.println(secondLargest(arr)); // Output: 4
    }
}