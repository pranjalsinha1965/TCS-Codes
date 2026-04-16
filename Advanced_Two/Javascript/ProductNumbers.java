package Advanced_Two.Javascript;
public class ProductNumbers {

    static int setBits(int n)
    {
        int count = 0;
        while (n != 0) {
            count += n& 1;
            n >>= 1;
        }
        return count;
    }
    static int countSetBits(int n)
    {
        int res = 0;
        for(int i=1; i<=n; i++)
        {
            res+=setBits(i);
        }
        return res;
    }
    public static void main(String[] args)
    {
        int n = 11;
        System.out.println(countSetBits(n));
    }
}
