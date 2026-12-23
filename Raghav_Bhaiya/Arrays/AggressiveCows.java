package Raghav_Bhaiya.Arrays;
import java.util.*; 
public class AggressiveCows {
    public static boolean isPossible(int[] stalls, int cows, int dist)
    {
        int count = 1; 
        int lastPosition = stalls[0]; 
        for(int i=1; i<stalls.length; i++)
        {
            if(stalls[i] - lastPosition >= dist)
            {
                count++; 
                lastPosition = stalls[i]; 
            }
            if(count >= cows)
            {
                return true; 
            }
        }
        return false; 
    }
    public static int aggressiveCows(int[] stalls, int cows)
    {
        // step-1: sort stall positions
        Arrays.sort(stalls); 
        int low = 1; 
        int high = stalls[stalls.length - 1] - stalls[0]; 
        int ans = 0; 
        while(low <= high)
        {
            int mid = low + (high - low) / 2; 
            if(isPossible(stalls, cows, mid))
            {
                ans = mid; 
                low = mid + 1; 
            }
            else 
            {
                high = mid - 1; 
            }
        }
        return ans; 
    }
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt(); 
        while(t-- > 0)
        {
            int n = scanner.nextInt(); 
            int c = scanner.nextInt(); 
            int[] stalls = new int[n]; 
            for(int i=0; i<n; i++)
            {
                stalls[i] = scanner.nextInt(); 
            }
            System.out.println(aggressiveCows(stalls, c)); 
        }
        scanner.close(); 
    }
}
