package Advanced;

public class ExceptionHandling {
    public static int getElementAtIndex(int[] arr, int index)
    {
        try {
            return arr[index];
        } catch (ArrayIndexOutOfBoundsException e) {
            return -1;
        }
    }
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 3};
        int index = 4;

        System.out.println(getElementAtIndex(arr, index)); // Output: -1
    }
}
