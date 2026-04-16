package HCL;
public class RotateArray {
    public static int[] rotateArray(int[] arr, int k)
    {
        int n = arr.length;
        k = k % n; // In case k is greater than n
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        return arr;
    }
    private static void reverse(int[] arr, int start, int end)
    {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }   
    }

    public static void main(String[] args)
    {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        int[] rotateArray = rotateArray(arr, k);
        for(int num : rotateArray) 
        {
            System.out.print(num + " ");
        }
    }
}