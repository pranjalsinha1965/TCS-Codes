package HCL;

import java.util.*;

public class SmallestSubstringDistinct {

    public static int smallestSubstringLength(String s) {
        // Step 1: Count unique characters in the string
        Set<Character> uniqueChars = new HashSet<>();
        for (char c : s.toCharArray()) {
            uniqueChars.add(c);
        }
        int required = uniqueChars.size();

        // Step 2: Sliding window variables
        Map<Character, Integer> freq = new HashMap<>();
        int formed = 0;
        int left = 0;
        int minLen = Integer.MAX_VALUE;

        // Step 3: Expand window
        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);
            freq.put(current, freq.getOrDefault(current, 0) + 1);

            if (freq.get(current) == 1) {
                formed++;
            }

            // Step 4: Shrink window when all unique chars are included
            while (formed == required) {
                minLen = Math.min(minLen, right - left + 1);

                char leftChar = s.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if (freq.get(leftChar) == 0) {
                    formed--;
                }
                left++;
            }
        }
        return minLen;
    }
    public static void main(String[] args) {
        String s = "abcda";
        System.out.println(smallestSubstringLength(s)); // Output: 4
    }
}
