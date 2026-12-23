import java.util.ArrayList; 
public class StringsBasicsMore {
    public static void main(String args[])
    {
        String s = "Kartikey"; 
        change(s); 
        System.out.println(s);
        String[] arr = {"Santosh", "Krish", "Hemant", "Preet"}; 
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i] + " "); 
        }
        ArrayList<String> al = new ArrayList<>(); 
        al.add("Shravani"); 
        al.add("Umang"); 
        al.add("Ayan"); 
        al.add("Shelly"); 
        al.add("Riva"); 
        System.out.println(al); 
        change2(al); 
    }
    private static void change2(ArrayList<String> alphanumeric)
    {
        alphanumeric.add("Biplab"); 
        alphanumeric.add("");
    }
    public static void change(String s)
    {
        s = "Lavish"; 
    }
}
