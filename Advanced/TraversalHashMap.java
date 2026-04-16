package Advanced;

import java.util.HashMap;
import java.util.Map;

public class TraversalHashMap {
    public static void main(String[] args)
    {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Vishal", 10);
        map.put("sachin", 30);
        map.put("vaibhav", 20);
        map.remove("Vishal");
        for (Map.Entry<String, Integer> e : map.entrySet())
        System.out.println("Key: " + e.getKey() + " Value: " + e.getValue());
    }
}
