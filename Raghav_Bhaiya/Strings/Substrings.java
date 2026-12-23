package Raghav_Bhaiya.Strings;
public class Substrings {
    public static void main(String args[]) {
        sol("ABC", "");
    }
    // public static String sol(String string, String ans) {
    //     int n = string.length();
    //     if (n == 0) {
    //         System.out.println(ans);
    //         return ans;
    //     }
    //     for (int i = 0; i < n; i++) {
    //         char ch = string.charAt(i); 
    //         sol(string.substring(i + 1), ans + ch);
    //     }
    //     return ans;
    // }
    public static String sol(String str, String ans)
    {
        if(str.length() == 0)
        {
            System.out.println(ans); 
            return ans; 
        }
        for(int i=0; i<str.length(); i++)
        {
            char ch = str.charAt(i); 
            sol(str.substring(i+1), ans + ch); 
        }
        return ans; 
    }
}
