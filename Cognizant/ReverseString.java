package Cognizant;

import java.util.Stack;
import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your string: ");
        String stringInput = scanner.nextLine();
        String reversedString = reverse(stringInput);
        System.out.println("Original string is: " + stringInput);
        System.out.println("Reversed String is: " + reversedString);
        scanner.close();
    }
    public static String reverse(String string)
    {
        Stack<Character> stack = new Stack<Character>();
        char[] reversedString = new char[string.length()];
        for(int i=0; i<string.length(); i++)
        {
            stack.push(string.charAt(i));
        }
        int i=0;
        while(!stack.isEmpty())
        {
            reversedString[i++] = stack.pop();
        }
        return new String(reversedString);
    }
}
