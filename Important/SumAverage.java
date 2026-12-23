package Important;

public class SumAverage {
    public static void sumAndAverage(int[] arr)
    {
        if(arr.length == 0) return; 
        long sum = 0; 
        for(int x : arr)
        {
            sum += x; 
        }
        double average = (double) sum / arr.length; 
        System.out.println("Sum: " + sum); 
        System.out.println("Average: " + average); 
    }
}
