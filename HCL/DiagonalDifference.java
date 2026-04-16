package HCL;
public class DiagonalDifference{
    public static int difference(int arr[][], int n)
    {
        // Initialize sum of diagonals 
        int d1 = 0;
        int d2 = 0;
        for(int i=0; i<n; i++)
        {
            for(int j=0; j<n; j++)
            {
                if(i == j)
                    d1 += arr[i][j];
                if(i == n - j - 1)
                    d2 += arr[i][j];
            }
        }
        return Math.abs(d1 - d2);
    }
    public static void main(String args[])
    {
        int n = 3;
        int arr[][] =  {
            {1, 2, 3},
            {4 , 5, 6},
            {9, 8, 9}
        };
        System.out.println(difference(arr, n));
    }
}