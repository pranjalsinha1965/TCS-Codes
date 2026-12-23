package Important;
import java.util.*; 
public class Anagrams {
    public static boolean isAnagram(String a, String b)
    {
        if(a.length() != b.length()) return false; 
        char[] x = a.toCharArray(); 
        char[] y = b.toCharArray(); 
        Arrays.sort(x); 
        Arrays.sort(y); 
        return Arrays.equals(x, y); 
    }
    public static void main(String args[])
    {
        String inputStringOne = "listen"; 
        String inputStringTwo = "silent"; 
        System.out.println(isAnagram(inputStringOne, inputStringTwo)); 
    }
}
