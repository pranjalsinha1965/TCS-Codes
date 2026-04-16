import java.util.Arrays;

public class Array_Insertions{
static void insertatbegin(int[] arr,int n,int value)
{
    for(int i=n-1;i>=0;i--)
    {   
        arr[i+1]=arr[i];
    }
    arr[0]=value;      
}
public static void main(String args[])
{
    int n=8;
    int arr[]={10,9,14,8,20,48,16,9,0};
    int value=40;
    System.out.println("Before inserting the value at beginning:");
    int[] array = new int[n];
     for(int i=0;i<n;i++)
    {
        array[i] = arr[i];
    }
    System.out.println(Arrays.toString(arr));
    System.out.println();
    insertatbegin(arr,n,value);
    System.out.println("After inserting the value at beginning:");
    int[] resultantArray = new int[n];
    for(int i=0;i<n;i++)    
    {
        resultantArray[i] = arr[i];
    }
    System.out.println(Arrays.toString(arr));
    System.out.println();
}
}
  
// import java.util.*;
// public class Solution{
//     public static int[] insertAtPosition(int[] arr, int pos, int x)
//     {
//         int[] newArr = new int[arr.length + 1];
//         for(int i=0; i<pos; i++)
//         {
//             newArr[i] = arr[i];
//         }
//         newArr[pos] = x;
//         for(int i=pos; i<arr.length; i++)
//         {
//             newArr[i+1] = arr[i];
//         }
//         return newArr;
//     }
// }

// public class Main{
//     public static void main(String args[])
//     {
//         int[] arr = {1, 2, 3};
//         int pos = 2, x = 3;
//         arr = Solution.insertAtPosition(arr, pos, x);
//         for(int num : arr)
//         {
//             System.out.println(num + " ");
//         }
//         System.out.println();1
//     }
// }