package Advanced_Two.BinarySearchAlgorithm;

public class IterativeBinarySearchAlgorithm {
    static int binarySearch(int arr[], int x)
    {
        int low = 0, high = arr.length - 1;
        while (low <= high)
        {
            int mid = low + (high - low) / 2; // fixed
            if (arr[mid] == x)
                return mid;
            if (arr[mid] < x)
                low = mid + 1;
            else 
                high = mid - 1;
        }
        return -1;
    }

    public static void main(String args[])
    {
        int arr[] = {2, 3, 4, 10, 40};
        int x = 10;
        int result = binarySearch(arr, x);
        if (result == -1)
            System.out.println("Element is not present in array");
        else 
            System.out.println("Element is present at index " + result);
    }
}

// Iterative Algorithm: O(log n) Time and O(1) Space
// Here we use a while loop to continue the process of comparing the key and splitting the search space in two halves.

