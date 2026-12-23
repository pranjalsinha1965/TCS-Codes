package Important;
import java.util.*; 
public class NonRepeatingCharacter {
    public static Character firstNonRepeating(String s)
    {
        Map<Character, Integer> map = new LinkedHashMap<>(); 
        for(char ch : s.toCharArray())
        {
            map.put(ch, map.getOrDefault(ch, 0) + 1); 
        }
        for(char ch : s.toCharArray())
        {
            if(map.get(ch) == 1) return ch; 
        }
        return null; 
    }
    public static void main(String args[])
    {
        String inputString = "swiss"; 
        System.out.println(firstNonRepeating(inputString)); 
    }
}
