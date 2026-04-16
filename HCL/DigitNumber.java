package HCL;

public class DigitNumber {
    public static int countDigit(int n)
    {
        if(n == 0)
        return 1;
        int count = 0;
        while(n != 0)
        {
            n = n / 10;
            ++count;
        }
        return count;
    }
    public static void main(String[] args)
    {
        int n = 567894;
        System.out.println(countDigit(n));
    }
}
