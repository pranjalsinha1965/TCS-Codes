package Advanced_Two.Javascript;
import java.util.*;

public class DeletionsPalindrome {
    public static int longestPalinSubseq(String s)
    {
        int n = s.length();
        int[] curr = new int[n];
        int[] prev = new int[n];

        for(int i=n-1; i>=0; i--)
        {
            curr[i] = 1;
            
            for(int j=i+1; j<n; j++)
            {
                if (s.charAt(i) == s.charAt(j))
                {
                    curr[j] = prev[j - 1] + 2;
                } else {
                    curr[j] = Math.max(prev[j], curr[j-1]);
                }
            }
            prev = Arrays.copyOf(curr, n);
    }
        return curr[n - 1];
    }   
    static int minDeletion(String s)
    {
        int n = s.length();

        int lps = longestPalinSubseq(s);

        return n - lps;
    }
    public static void main(String[] args)
    {
        String s = "aebcbda";
        System.out.println(minDeletion(s));
    }
}
