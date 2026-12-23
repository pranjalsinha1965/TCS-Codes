package Raghav_Bhaiya.Recursion;

public class GlobalVariable {
    static int x = 20; 
    public static void main(String[] args)
    {
        int x = 10;
        change(x); 
        System.out.println(x);
        fun(x);
    }
    public static void change(int x)
    {
        x = 20; 
    }
    public static void fun(int x)
    {
        System.out.println(x); 
    }
}
