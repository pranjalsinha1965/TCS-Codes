import java.util.Arrays;

class TestMedian {
    static private void getMedian(int[] arr, int n) {
        Arrays.sort(arr); 
        if (n % 2 == 0) {
            int ind1 = (n / 2) - 1;
            int ind2 = (n / 2);
            System.out.print((double) (arr[ind1] + arr[ind2]) / 2);
        } else {
            System.out.print(arr[(n / 2)]);
        }
    }
    public static void main(String[] args) {
        int[] arr = {4, 7, 1, 2, 5, 6};
        int n = arr.length; 
        System.out.print("The median of the array is: ");
        getMedian(arr, n);
    }
}

// import java.util.Arrays; 
// public class Main{
//     public static double Median(int[] arr)
//     {
//         Arrays.sort(arr);
//         int n = arr.length;
//         if(n % 2 != 0)
//         {
//             return arr[n / 2]; 
//         }
//         return (double) ((arr[n / 2 - 1]) + (arr[n / 2]) / 2.0); 
//     }
// }
