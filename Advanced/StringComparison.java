package Advanced;

public class StringComparison {
    public static boolean compareStrings(String s1, String s2) {
        // Comparison using '==' operator (checks reference equality)
        System.out.println("Comparison using '==':");
        if (s1 == s2) {
            System.out.println("s1 and s2 refer to the same object (== returned true).");
        } else {
            System.out.println("s1 and s2 refer to different objects (== returned false).");
        }
        // Comparison using 'equals()' method (checks content equality)
        System.out.println("\nComparison using 'equals()':");
        if (s1.equals(s2)) {
            System.out.println("s1 and s2 have the same content (equals() returned true).");
            return true;
        } else {
            System.out.println("s1 and s2 do not have the same content (equals() returned false).");
            return false;
        }
    }
    public static void main(String[] args) {
        // Example 1: s1 is a literal, s2 is a new String object (different references, same content)
        String s1 = "hello";
        String s2 = new String("hello");
        System.out.println("--- Example 1 Input: s1 = \"hello\", s2 = new String(\"hello\") ---");
        boolean result1 = compareStrings(s1, s2);
        System.out.println("Final Output (using equals()): " + result1);
        System.out.println("\n------------------------------------------------\n");
        // Example 2: s3 and s4 are string literals (same reference and content due to string pool)
        String s3 = "world";
        String s4 = "world";
        System.out.println("--- Example 2 Input: s3 = \"world\", s4 = \"world\" ---");
        boolean result2 = compareStrings(s3, s4);
        System.out.println("Final Output (using equals()): " + result2);

        System.out.println("\n------------------------------------------------\n");

        // Example 3: Different content
        String s5 = "test";
        String s6 = "Test"; // Case matters
        System.out.println("--- Example 3 Input: s5 = \"test\", s6 = \"Test\" ---");
        boolean result3 = compareStrings(s5, s6);
        System.out.println("Final Output (using equals()): " + result3);
    }
}
