package Important;
import java.util.LinkedHashSet;
public class RemoveDuplicates {
    public static int[] removeDuplicates(int[] arr)
    {
        LinkedHashSet<Integer> set = new LinkedHashSet<>(); 
        for(int x : arr)
        {
            set.add(x); 
        }
        return set.stream().mapToInt(Integer::intValue).toArray(); 
    }
}
