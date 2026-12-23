public class MaxMinDigit
{
static private void MinMax(int n)
{
	int d;
	int mini = Integer.MAX_VALUE;
	int maxi = Integer.MIN_VALUE;
	while (n != 0)
	{
		d = n % 10;
		mini = Math.min(mini,d);
		maxi = Math.max(maxi,d);
		n = n / 10;
	}
	System.out.println("The minimum number is: "+mini);
	System.out.print("The maximum number is: "+maxi);
}
public static void main(String[] args)
{
	int n = 4726;
	MinMax(n);
}
}

// class Solution {
//     public ArrayList<Integer> getMinMax(int[] arr) {
//         // code Here
//         int n = arr.length; 
//         int d;
//         int mini = Integer.MAX_VALUE;
//         int maxi = Integer.MIN_VALUE;
//         for(int num : arr)
//         {
//             mini = Math.min(mini, num);
//             maxi = Math.max(maxi, num); 
//         }
//         ArrayList<Integer> resultantArray = new ArrayList<>();
//         resultantArray.add(mini);
//         resultantArray.add(maxi);
//         return resultantArray; 
//     }
// }
