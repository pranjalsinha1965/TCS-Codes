package Advanced_Two.Javascript;

public class toggleChar {
    static String toggleCharacter(String input)
    {
        char[] chars = input.toCharArray();
        for(int i=0; i<chars.length; i++)
        {
            if (Character.isAlphabetic(chars[i]))
            {
                chars[i] ^= (1 << 5);
            }
        }
        return new String(chars);
    }    
    public static void main(String[] args)
    {
        String s = "GeEkSfOrGEkS";
        String toggled = toggleCharacter(s);
        System.out.println(toggled);
    }
}
