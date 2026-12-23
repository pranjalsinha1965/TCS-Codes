public class Average_Array {
    public static void main(String[] args)
    {
        int n = 5;
        int arr[] = {1, 2, 3, 4, 5};
        double sum = 0;
        for(int i=0; i<n; i++)
        {
            sum += (double) arr[i];
        }
        double average = sum / n;
        System.out.println("The average is: " + average);
    }
    public static int AverageMean(int[] arr)
    {
        int n = arr.length;
        int sum = 0;
        for(int i=0; i<n; i++)
        {
            sum += arr[i]; 
        }
        double average_array = (double) sum / n;
        return (int) Math.floor(average_array); 
    }
}
  

