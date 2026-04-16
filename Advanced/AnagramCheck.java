package Advanced;

import java.util.HashMap;

public class AnagramCheck {
    static boolean areAnagram(String s1, String s2) {
        if(s1.length() != s2.length())
        {
            return false;
        }

        //create a hashmap to store 
        //character frequencies 
        HashMap<Character, Integer> charCount = new HashMap<>();

        //count frequency of each 
        //character in string s1
        for (char ch : s1.toCharArray())
        charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);

        // count frequency of each 
        // character in string s2 
        for (var pair : charCount.entrySet())
        {
            if (pair.getValue() != 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args)
    {
        String s1 = "geeks";
        String s2 = "kseeg";
        System.out.println(areAnagram(s1, s2) ? "true" : "false");
    }
}
