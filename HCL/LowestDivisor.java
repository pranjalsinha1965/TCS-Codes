package HCL;
public class LowestDivisor {
    public static int lowestDivisor(int n) {
        if (n <= 1) return -1;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return i;
        }
        return n;
    }

    public static void main(String[] args) {
        System.out.println(lowestDivisor(12)); // Output: 2
        System.out.println(lowestDivisor(17)); // Output: 17
    }
}