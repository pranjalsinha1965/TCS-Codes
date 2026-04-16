package Advanced_Two.Javascript;
import java.util.Scanner;
public class PowerCalculation {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int E1 = scanner.nextInt();
        int T1 = scanner.nextInt();
        int E2 = scanner.nextInt();
        int T2 = scanner.nextInt();
        int power1 = E1 / T1;
        int power2 = E2 / T2;

        int totalPower = power1 + power2;
        System.out.println(totalPower);

        scanner.close();

    }
}
