package Important;

public class CountVowelsConsonants {
    public static void countLetters(String s)
    {
        int vowels = 0, consonants = 0; 
        for(char ch : s.toLowerCase().toCharArray())
        {
            if(ch >= 'a' && ch <= 'z')
            {
                if("aeiou".indexOf(ch) >= 0)
                vowels++; 
                else 
                consonants++; 
            }
        }
        System.out.println("Vowels: " + vowels); 
        System.out.println("Consonants: " + consonants); 
    }
}
