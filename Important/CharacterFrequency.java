package Important;
import java.util.*; 
public class CharacterFrequency {
    static Map<Character, Integer> frequency(String s)
    {
        Map<Character, Integer> map = new LinkedHashMap<>(); 
        for(char ch : s.toCharArray())
        {
            map.put(ch, map.getOrDefault(ch, 0) + 1); 
        }
        return map; 
    }
}
