package HCL;

import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.Map;
import java.util.Comparator;

public class SortString {
    // class to represent [frequency, character ASCII]
    static class CharFreq {
        int freq;
        int ch;

        CharFreq(int freq, int ch)
        {
            this.freq = freq;
            this.ch = ch;
        }
    }
    // custom comparator for PriorityQueue 
    static class Compare implements Comparator<CharFreq>{
        public int compare(CharFreq a, CharFreq b)
        {
            if (a.freq == b.freq)
            {
                return a.ch - b.ch;
            }
            return a.freq - b.freq;
        }
    }
    static String frequencySort(String s)
    {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char ch: s.toCharArray())
        {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<CharFreq> minHeap = new PriorityQueue<>(new Compare());

        for(Map.Entry<Character, Integer> entry : freqMap.entrySet())
        {
            minHeap.add(new CharFreq(entry.getValue(), (int) entry.getKey()));
        }

        StringBuilder ans = new StringBuilder();

        while(!minHeap.isEmpty())
        {
            CharFreq top = minHeap.poll();
            for (int i=0; i<top.freq; i++)
            {
                ans.append((char) top.ch);
            }
        }
        return ans.toString();
    }
    public static void main(String[] args)
    {
        String s = "geekforgeeks";
        System.out.println(frequencySort(s));
    }
}
