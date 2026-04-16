package Cognizant;
import java.util.ArrayList;
public class DuplicateElements{
    public static ArrayList<Integer> findDuplicates(int[] arr)
    {
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0; i<arr.length; i++)
        {     
            int cnt = 0;
            for (int it : ans)
            {
                if(arr[i] == it)
                {
                    cnt++;
                    break;
                }
            }
            if(cnt > 0) continue;
            for(int j=i+1; j<arr.length; j++)
            {
                if(arr[i] == arr[j])
                {
                    cnt++;
                    break;
                }
            }
            if ( cnt > 0) ans.add(arr[i]);
        }
        return ans;
    }
    public static void main(String[] args)
    {
        int[] arr = {2, 3, 1, 2, 3};
        ArrayList<Integer> res = findDuplicates(arr);
        for (int ele : res) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}