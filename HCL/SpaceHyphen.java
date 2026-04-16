package HCL;

public class SpaceHyphen {
    public static String replaceString(String str)
    {
        String s = "";
        for(int i=0; i<str.length(); i++)
        {
            if(str.charAt(i) == ' ')
            s += '-';
            else 
            s += str.charAt(i);
        }
        return s;
    }
    public static void main(String[] args)
    {
        String str = "A Computer Sicence portal for geeks";
        System.out.println(replaceString(str));
    }
}
