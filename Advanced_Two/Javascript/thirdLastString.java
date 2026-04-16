package Advanced_Two.Javascript;
// Recursive Java program to count 
// total number of consonants 
import java.util.*;
import java.lang.*;

class thirdLastString
{

// Function to check for consonant
static boolean isConsonant(char ch)
{
    // To handle lower case
    ch = Character.toUpperCase(ch);

    return (ch == 'A' || ch == 'E' || 
            ch == 'I' || ch == 'O' || 
            ch == 'U')== false && ch >= 65 && ch <= 90;
}

// to count total number 
// of consonants from  0 to n-1
static int totalConsonants(String str, int n)
{
    if (n == 1)
    {
        if(isConsonant(str.charAt(0)))
            return 1;
        else
            return 0;
    }
    
    if(isConsonant(str.charAt(n - 1)))
        return totalConsonants(str, n - 1) + 1;
    else
        return totalConsonants(str, n - 1);
}

// Driver code
public static void main(String args[])
{
    String str = "abc de";
    System.out.println(totalConsonants(str, str.length()));
}
}

// This code is contributed by
// Surendra_Gangwar