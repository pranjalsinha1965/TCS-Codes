package Advanced_Two.Javascript;
public class MaximumProduct{
    static void findPoints(int l1, int r1, int l2, int r2)
    {
        int x = (l1 != l2) ? Math.min(l1, l2) : -1;
        int y = (r1 != r2) ? Math.min(r1, r2) : -1;
        System.out.println(x + " " + y);
    }
    public static void main(String[] args)
    {
        int l1 = 5, r1 = 10, l2 = 1, r2 = 7;
        findPoints(l1, r1, l2, r2);
    }
}