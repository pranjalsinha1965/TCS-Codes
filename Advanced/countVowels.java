package Advanced;

// import java.util.*;
import java.io.*;
import java.util.ArrayList;

public class countVowels {
    public static void main(String[] args) throws IOException{
        String str = "Geekforgeeks";
        str = str.toLowerCase();
        int count = 0;
        String vow = "aeiou";
        ArrayList<Character> vowels = new ArrayList<>();
        
        for(int i=0; i<vow.length(); i++)
        {
            vowels.add(vow.charAt(i));
        }

        for(int i=0; i<str.length(); i++)
        {
            if(vowels.contains(str.charAt(i)))
            {
                count++;
            }
        }
        System.out.println("Total no. of vowels in string are: " + count);
    }
}