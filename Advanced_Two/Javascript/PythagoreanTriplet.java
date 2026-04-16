package Advanced_Two.Javascript;
import java.util.Scanner;

public class PythagoreanTriplet {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for(int i=0; i<n; i++)
        {
            long a = scanner.nextLong();
            long b = scanner.nextLong();

            double hypotenuse = Math.sqrt((double) a * a + (double) b * b);

            long result = (long) Math.ceil(hypotenuse);

            System.out.println(result);
        }
        scanner.close();
    }    
}
