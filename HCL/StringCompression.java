package HCL;
// Java code for the above approach:

// import java.io.*;

class GFG {

    // Function to check the compressed string.
    static int checkCompressed(String s, String t)
    {
        int n = 0;
        boolean flag = true;
        int j = 0;
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) >= '0' && t.charAt(i) <= '9') {
                n *= 10;
                if (n > 100000)
                    return 0;
                n += (int)t.charAt(i) - '0';
                j--;
            }
            else {
                j += n;
                if (t.charAt(i) != s.charAt(j)) {
                    flag = false;
                    break;
                }
                n = 0;
            }
            j++;
        }
        j += n;
        if (j != s.length())
            flag = false;

        if (flag)
            return 1;
        else
            return 0;
    }

    public static void main(String[] args)
    {
        String S = "GEEKSFORGEEKS", T = "G7G3S";
        int ans = checkCompressed(S, T);
        System.out.println(ans);
    }
}

// This code is contributed by karthik.