
import java.util.Stack;
public class rough{
    public static void main(String args[])
    {
        Stack<Character> stack = new Stack<>(); 
        String str = "HELLO"; 
        char[] reversedString = new char[str.length()]; 
        for (int i=0; i<str.length(); i++)
        {
            stack.push(str.charAt(i)); 
        }
        int i=0; 
        while(!stack.isEmpty())
        {
            reversedString[i++] = stack.pop(); 
        }
        str = new String(reversedString); 
        System.out.print("The reversed string is: " + str); 
    }
}