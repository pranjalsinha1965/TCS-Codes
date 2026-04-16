package HCL;
import java.util.HashMap;

public class NonrepeatingCharacter {
    public static char firstNonRepeatingChar(String s) {
        HashMap<Character, Integer> charCount = new HashMap<>();
        for (char c : s.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }
        for (char c : s.toCharArray()) {
            if (charCount.get(c) == 1) {
                return c;
            }
        }
        return '\0'; // Return null character if no non-repeating character found
    }

    public static void main(String[] args) {
        String str1 = "swiss";
        System.out.println(firstNonRepeatingChar(str1)); // Output: w

        String str2 = "aabbccz";
        System.out.println(firstNonRepeatingChar(str2)); // Output: (null character)
    }
}
