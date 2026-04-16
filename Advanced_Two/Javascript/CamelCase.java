package Advanced_Two.Javascript;
import java.util.Scanner;
public class CamelCase{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        String inputString = scanner.nextLine();

        camelCase(inputString);

        scanner.close();
    }
    public static void camelCase(String s)
    {
        StringBuilder word = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if (Character.isUpperCase(ch) && i > 0) {
                System.out.println(word.toString().toUpperCase());
                word.setLength(0);
            }
            
            word.append(ch);
        }
        
        if (word.length() > 0) {
            System.out.println(word.toString().toUpperCase());
        }
    }
}