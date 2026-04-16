package HCL;

public class LoopYear {
    static boolean checkYear(int n)
    {
        if (n % 4 == 0)
        {
            if (n % 100 == 0){
            return n % 400 == 0;
        }
            return true;
        } 
        return false;
    }
    public static void main(String args[])
    {
        int year = 2000;
        if (checkYear(year)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
