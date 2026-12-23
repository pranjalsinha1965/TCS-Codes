package Important;

public class SecondLargest {
    public static int[] largestTwo(int[] arr)
    {
        Integer first = null, second = null; 
        for(int x : arr)
        {
            if(first == null || x > first)
            {
                second = first; 
                first = x; 
            }
            else if(x != first && (second == null || x> second))
            {
                second = x; 
            }
        }
        if(second == null)
        {
            throw new IllegalArgumentException("No second distinct largest element"); 
        }
        return new int[]{first, second}; 
    }
    public static void main(String args[])
    {
        int arr[] = {10, 5, 20, 8}; 
        System.out.println(largestTwo(arr)); 
    }
}
