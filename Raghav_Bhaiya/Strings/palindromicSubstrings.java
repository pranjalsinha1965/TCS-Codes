package Raghav_Bhaiya.Strings;
public class palindromicSubstrings{
    public static void main(String args[])
    {
        String solOne = "abc"; 
        int resultantOne = sol(solOne); 
        System.out.println(resultantOne); 
        String solTwo = "aaa"; 
        int reauStringTwo = sol(solTwo); 
        System.out.println(reauStringTwo); 
    }
    public static int sol(String s)
    {
        int cnt = 0; 
        int n = s.length(); 
        for(int i=0; i<n; i++)
        {
            for(int j=i; j<n; j++)
            {
                String str = s.substring(i, j+1); 
                boolean res = palindrome(str); 
                if(res == true)
                {
                    cnt++; 
                }
            }
        }
        return cnt; 
    }
    public static boolean palindrome(String str)
    {
        int i = 0; 
        int j = str.length() - 1; 
        while(i < j)
        {
            if(str.charAt(i) != str.charAt(j))
            {
                return false; 
            }
            i++; 
            j--; 
        }
        return true; 
    }
}